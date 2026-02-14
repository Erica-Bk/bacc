package com.example.service;

import com.example.dto.*;
import com.example.entity.*;
import com.example.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class OptimisationService {

    private final ReservationRepository reservationRepo;
    private final ParametreRepository parametreRepo;
    private final VehiculeRepository vehiculeRepo;
    private final HotelRepository hotelRepo;
    private final DistanceRepository distanceRepo;

    public OptimisationService(ReservationRepository reservationRepo,
                              ParametreRepository parametreRepo,
                              VehiculeRepository vehiculeRepo,
                              HotelRepository hotelRepo,
                              DistanceRepository distanceRepo) {
        this.reservationRepo = reservationRepo;
        this.parametreRepo = parametreRepo;
        this.vehiculeRepo = vehiculeRepo;
        this.hotelRepo = hotelRepo;
        this.distanceRepo = distanceRepo;
    }

    public OptimisationDTO optimiser(LocalDate date) {

        Parametre param = recupererParametre();
        int ta = param.getTempsAttente();
        double vitesse = param.getVitesseMoyenne();

        Hotel tnr = recupererTnr();

        List<Reservation> reservations = recupererReservationsDuJour(date);
        List<GroupeDTO> groupes = creerGroupes(reservations, ta);

        List<EtatVehicule> etatsVehicules = initialiserEtatVehicules(date);
        List<TrajetDTO> trajets = new ArrayList<>();

        for (GroupeDTO g : groupes) {

            LocalDateTime heureGroupe = g.getDebut();

            // on reprend les reservations du groupe via leurs IDs
            List<Reservation> group = recupererReservationsDuGroupe(g);

            // ordre dépôts : proche TNR d'abord
            List<Reservation> depots = trierParProximiteTnr(group, tnr);

            int totalPassagers = totalPassagers(group);

            EtatVehicule etatChoisi = choisirVehicule(totalPassagers, depots.get(0).getHotel(), tnr, etatsVehicules, heureGroupe);

            LocalDateTime depart = maxDate(heureGroupe, etatChoisi.getDispoTnr());

            int dureeMin = calculerDureeTourneeMinutes(tnr, depots, vitesse);

            LocalDateTime retourTnr = depart.plusMinutes(dureeMin);

            // mise à jour dispo
            etatChoisi.setDispoTnr(retourTnr);

            Vehicule v = etatChoisi.getVehicule();
            String carburant = (v.getCarburant() != null) ? v.getCarburant().getNom() : null;

            List<ReservationDTO> depotsDTO = new ArrayList<>();
            for (Reservation r : depots) depotsDTO.add(convertirReservation(r));

            trajets.add(new TrajetDTO(
                    v.getNumero(),
                    carburant,
                    depart,
                    retourTnr,
                    dureeMin,
                    depotsDTO
            ));
        }

        return new OptimisationDTO(date, ta, groupes, trajets);
    }

    // -------------------- fonctions simples --------------------

    private Parametre recupererParametre() {
        return parametreRepo.findTopByOrderByIdDesc()
                .orElseThrow(() -> new RuntimeException("Parametre introuvable (table parametre vide)"));
    }

    private Hotel recupererTnr() {
        Hotel tnr = hotelRepo.findByNomIgnoreCase("TNR");
        if (tnr == null) throw new RuntimeException("Hotel TNR introuvable");
        return tnr;
    }

    private List<EtatVehicule> initialiserEtatVehicules(LocalDate date) {
        List<Vehicule> vehicules = vehiculeRepo.findAll();
        List<EtatVehicule> etats = new ArrayList<>();

        LocalDateTime debutJour = date.atStartOfDay();
        for (Vehicule v : vehicules) {
            etats.add(new EtatVehicule(v, debutJour));
        }
        return etats;
    }

    private List<Reservation> recupererReservationsDuJour(LocalDate date) {
        LocalDateTime debut = date.atStartOfDay();
        LocalDateTime fin = date.plusDays(1).atStartOfDay().minusNanos(1);
        return reservationRepo.findByDateHeureArriveeBetweenOrderByDateHeureArriveeAsc(debut, fin);
    }

    private List<GroupeDTO> creerGroupes(List<Reservation> reservations, int taMinutes) {
        List<GroupeDTO> groupes = new ArrayList<>();
        boolean[] dejaPris = new boolean[reservations.size()];

        for (int i = 0; i < reservations.size(); i++) {
            if (dejaPris[i]) continue;

            Reservation r0 = reservations.get(i);
            LocalDateTime debut = r0.getDateHeureArrivee();
            LocalDateTime fin = debut.plusMinutes(taMinutes);

            List<ReservationDTO> list = new ArrayList<>();

            for (int j = i; j < reservations.size(); j++) {
                if (dejaPris[j]) continue;

                Reservation r = reservations.get(j);
                LocalDateTime h = r.getDateHeureArrivee();

                boolean dansFenetre = !h.isBefore(debut) && !h.isAfter(fin);
                if (dansFenetre) {
                    dejaPris[j] = true;
                    list.add(convertirReservation(r));
                }
            }

            groupes.add(new GroupeDTO(debut, fin, list));
        }

        return groupes;
    }

    private List<Reservation> recupererReservationsDuGroupe(GroupeDTO g) {
        List<Reservation> list = new ArrayList<>();
        for (ReservationDTO dto : g.getReservations()) {
            Reservation r = reservationRepo.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Reservation introuvable id=" + dto.getId()));
            list.add(r);
        }
        list.sort(Comparator.comparing(Reservation::getDateHeureArrivee));
        return list;
    }

    private int totalPassagers(List<Reservation> list) {
        int total = 0;
        for (Reservation r : list) total += r.getNbrpersonnes();
        return total;
    }

    private EtatVehicule choisirVehicule(int placesBesoin, Hotel hotelCible, Hotel tnr,
                                         List<EtatVehicule> etats, LocalDateTime heureGroupe) {

        // 1) véhicules avec assez de places
        List<EtatVehicule> okPlaces = new ArrayList<>();
        for (EtatVehicule e : etats) {
            if (e.getVehicule().getNbrPlaces() >= placesBesoin) okPlaces.add(e);
        }
        if (okPlaces.isEmpty()) throw new RuntimeException("Aucun véhicule n'a assez de places");

        // 2) ceux dispo à l'heure du groupe
        List<EtatVehicule> dispo = new ArrayList<>();
        for (EtatVehicule e : okPlaces) {
            if (!e.getDispoTnr().isAfter(heureGroupe)) dispo.add(e);
        }

        List<EtatVehicule> base = dispo.isEmpty() ? okPlaces : dispo;

        // 3) distance min TNR -> hotelCible (même distance pour tous, mais on garde la règle)
        // ici, on ne filtre pas car la distance ne dépend pas du véhicule. (règle conservée)

        // 4) carburant gasoil si possible
        List<EtatVehicule> gasoil = new ArrayList<>();
        for (EtatVehicule e : base) {
            Vehicule v = e.getVehicule();
            if (v.getCarburant() != null && "Gasoil".equalsIgnoreCase(v.getCarburant().getNom())) {
                gasoil.add(e);
            }
        }
        List<EtatVehicule> afterCarb = gasoil.isEmpty() ? base : gasoil;

        // 5) places les plus proches
        int bestGap = Integer.MAX_VALUE;
        List<EtatVehicule> afterPlaces = new ArrayList<>();
        for (EtatVehicule e : afterCarb) {
            int gap = e.getVehicule().getNbrPlaces() - placesBesoin;
            if (gap < bestGap) {
                bestGap = gap;
                afterPlaces.clear();
                afterPlaces.add(e);
            } else if (gap == bestGap) {
                afterPlaces.add(e);
            }
        }

        // 6) si aucun n'était dispo, prendre celui qui se libère le plus tôt
        if (dispo.isEmpty()) {
            EtatVehicule meilleur = afterPlaces.get(0);
            for (EtatVehicule e : afterPlaces) {
                if (e.getDispoTnr().isBefore(meilleur.getDispoTnr())) {
                    meilleur = e;
                }
            }
            return meilleur;
        }

        // sinon random si égalité
        return afterPlaces.get(new Random().nextInt(afterPlaces.size()));
    }

    private List<Reservation> trierParProximiteTnr(List<Reservation> reservations, Hotel tnr) {
        List<Reservation> copy = new ArrayList<>(reservations);
        copy.sort(Comparator.comparingDouble(r -> distanceKm(tnr, r.getHotel())));
        return copy;
    }

    private int calculerDureeTourneeMinutes(Hotel tnr, List<Reservation> depots, double vitesseKmH) {
        if (depots.isEmpty()) return 0;

        double km = 0.0;

        km += distanceKm(tnr, depots.get(0).getHotel());

        for (int i = 0; i < depots.size() - 1; i++) {
            km += distanceKm(depots.get(i).getHotel(), depots.get(i + 1).getHotel());
        }

        km += distanceKm(depots.get(depots.size() - 1).getHotel(), tnr);

        double minutes = (km / vitesseKmH) * 60.0;
        return (int) Math.ceil(minutes);
    }

    private double distanceKm(Hotel a, Hotel b) {
        if (a == null || b == null) throw new RuntimeException("Hotel null dans distance");
        if (a.getId() == b.getId()) return 0.0;

        return distanceRepo.findByHotel1AndHotel2(a, b)
                .map(Distance::getDistanceKm)
                .orElseGet(() -> distanceRepo.findByHotel1AndHotel2(b, a)
                        .map(Distance::getDistanceKm)
                        .orElseThrow(() -> new RuntimeException("Distance introuvable entre " + a.getNom() + " et " + b.getNom()))
                );
    }

    private ReservationDTO convertirReservation(Reservation r) {
        String hotelNom = (r.getHotel() != null) ? r.getHotel().getNom() : null;
        return new ReservationDTO(
                r.getId(),
                r.getNom(),
                r.getPrenom(),
                r.getNbrpersonnes(),
                r.getDateHeureArrivee(),
                hotelNom
        );
    }

    private LocalDateTime maxDate(LocalDateTime a, LocalDateTime b) {
        return a.isAfter(b) ? a : b;
    }
}
