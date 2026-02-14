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

        // ============================================================
        // 1) PARAMETRES (depuis la table parametre)
        //    - tempsAttente (TA) : pour créer les groupes
        //    - vitesseMoyenne : pour calculer la durée trajet
        // ============================================================
        Parametre param = recupererParametre();
        int ta = param.getTempsAttente();
        double vitesse = param.getVitesseMoyenne();

        // ============================================================
        // 2) RECUPERER TNR (point départ / retour des véhicules)
        // ============================================================
        Hotel tnr = recupererTnr();

        // ============================================================
        // 3) RECUPERER RESERVATIONS DU JOUR (ASC)
        //    - Filtre par date
        //    - Order by heure ASC
        // ============================================================
        List<Reservation> reservations = recupererReservationsDuJour(date);

        // ============================================================
        // 4) CREER LES GROUPES SELON TA
        //    Règle :
        //    - On lit les réservations triées
        //    - Pour une réservation H1 : fenêtre [H1, H1+TA]
        //    - Toutes les réservations dans cette fenêtre => même groupe
        //    - Celles déjà groupées => on ne refait plus TA dessus
        // ============================================================
        List<GroupeDTO> groupes = creerGroupes(reservations, ta);

        // ============================================================
        // 5) INITIALISER ETAT VEHICULES
        //    Pour chaque véhicule :
        //    - dispoTnr = début de journée (toutes dispo au départ)
        //    - kmTotal = 0 (aucun trajet au début)
        // ============================================================
        List<EtatVehicule> etatsVehicules = initialiserEtatVehicules(date);

        // ============================================================
        // 6) RESULTAT FINAL : liste de trajets
        // ============================================================
        List<TrajetDTO> trajets = new ArrayList<>();

        // ============================================================
        // 7) POUR CHAQUE GROUPE
        //    - soit 1 voiture prend tout
        //    - soit split (plus grand d'abord, remplissage)
        // ============================================================
        for (GroupeDTO g : groupes) {

            LocalDateTime heureGroupe = g.getDebut();
            List<Reservation> group = recupererReservationsDuGroupe(g);

            // Traiter groupe avec toutes tes règles
            List<TrajetDTO> trajetsGroupe = traiterGroupe(group, tnr, vitesse, etatsVehicules, heureGroupe);
            trajets.addAll(trajetsGroupe);
        }

        return new OptimisationDTO(date, ta, vitesse, groupes, trajets);

    }

    // ===================== BASIC DATA =====================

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

        // Tous les véhicules sont dispo au début du jour + kmTotal=0
        List<Vehicule> vehicules = vehiculeRepo.findAll();
        List<EtatVehicule> etats = new ArrayList<>();

        LocalDateTime debutJour = date.atStartOfDay();
        for (Vehicule v : vehicules) {
            etats.add(new EtatVehicule(v, debutJour)); // kmTotal initialisé dans EtatVehicule
        }

        return etats;
    }

    private List<Reservation> recupererReservationsDuJour(LocalDate date) {
        LocalDateTime debut = date.atStartOfDay();
        LocalDateTime fin = date.plusDays(1).atStartOfDay().minusNanos(1);

        // Réservations triées ASC par heure
        return reservationRepo.findByDateHeureArriveeBetweenOrderByDateHeureArriveeAsc(debut, fin);
    }

    // ===================== GROUPES (TA) =====================

    private List<GroupeDTO> creerGroupes(List<Reservation> reservations, int taMinutes) {

        // Règle : créer des groupes avec fenêtre [H1, H1+TA]
        // - si une réservation tombe dans la fenêtre => même groupe
        // - et on la marque "dejaPris" pour ne plus refaire TA dessus

        List<GroupeDTO> groupes = new ArrayList<>();
        boolean[] dejaPris = new boolean[reservations.size()];

        for (int i = 0; i < reservations.size(); i++) {

            if (dejaPris[i]) continue;

            Reservation r0 = reservations.get(i);
            LocalDateTime debut = r0.getDateHeureArrivee();         // H1
            LocalDateTime fin = debut.plusMinutes(taMinutes);       // H1 + TA

            List<ReservationDTO> list = new ArrayList<>();

            for (int j = i; j < reservations.size(); j++) {

                if (dejaPris[j]) continue;

                Reservation r = reservations.get(j);
                LocalDateTime h = r.getDateHeureArrivee();

                // Dans [debut, fin] (inclus)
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
        // On reprend les entities Reservation via leurs IDs (pour avoir hotel, etc.)
        List<Reservation> list = new ArrayList<>();
        for (ReservationDTO dto : g.getReservations()) {
            Reservation r = reservationRepo.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Reservation introuvable id=" + dto.getId()));
            list.add(r);
        }

        list.sort(Comparator.comparing(Reservation::getDateHeureArrivee));
        return list;
    }

    // ===================== PASSAGERS =====================

    private int totalPassagers(List<Reservation> list) {
        int total = 0;
        for (Reservation r : list) total += r.getNbrpersonnes(); // garde ton nom
        return total;
    }

    // ===================== CHOIX VEHICULE (TES CONDITIONS) =====================

    private EtatVehicule choisirVehicule(int placesBesoin, Hotel hotelCible, Hotel tnr,
                                         List<EtatVehicule> etats, LocalDateTime heureGroupe) {

        // ============================================================
        // Conditions (dans l'ordre EXACT que tu as demandé) :
        //
        // 1) nbrPlaces >= nbrPersonnes
        // 2) Minimum trajet => véhicule qui a fait le MINIMUM de kmTotal
        // 3) Choix carburant => Gasoil (si pas de gasoil => essence)
        // 4) nbrPlaces proche de nbrPersonnes (gap minimal)
        // 5) Random si égalité
        //
        // + Disponibilité :
        // - si possible choisir une voiture dispo à l'heure du groupe
        // - sinon on prend la voiture qui se libère le plus tôt (depart réel = dispo)
        // ============================================================

        // 1) Filtre capacité
        List<EtatVehicule> okPlaces = new ArrayList<>();
        for (EtatVehicule e : etats) {
            if (e.getVehicule().getNbrPlaces() >= placesBesoin) okPlaces.add(e);
        }
        if (okPlaces.isEmpty()) throw new RuntimeException("Aucun véhicule n'a assez de places");

        // Disponibilité : véhicules dispo à l'heure du groupe
        List<EtatVehicule> dispo = new ArrayList<>();
        for (EtatVehicule e : okPlaces) {
            if (!e.getDispoTnr().isAfter(heureGroupe)) dispo.add(e);
        }

        // base = dispo si possible, sinon okPlaces (on prendra le plus tôt dispo)
        List<EtatVehicule> base = dispo.isEmpty() ? okPlaces : dispo;

        // 2) Minimum trajet : le kmTotal le plus petit
        double minKm = Double.MAX_VALUE;
        List<EtatVehicule> afterTrajet = new ArrayList<>();
        for (EtatVehicule e : base) {
            double km = e.getKmTotal();
            if (km < minKm) {
                minKm = km;
                afterTrajet.clear();
                afterTrajet.add(e);
            } else if (km == minKm) {
                afterTrajet.add(e);
            }
        }

        // 3) Carburant : Gasoil prioritaire
        List<EtatVehicule> gasoil = new ArrayList<>();
        for (EtatVehicule e : afterTrajet) {
            Vehicule v = e.getVehicule();
            if (v.getCarburant() != null && "Gasoil".equalsIgnoreCase(v.getCarburant().getNom())) {
                gasoil.add(e);
            }
        }
        List<EtatVehicule> afterCarb = gasoil.isEmpty() ? afterTrajet : gasoil;

        // 4) Places proches : gap minimal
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

        // Si aucun véhicule n'était dispo à l'heure :
        // => on prend celui qui se libère le plus tôt
        if (dispo.isEmpty()) {
            EtatVehicule meilleur = afterPlaces.get(0);
            for (EtatVehicule e : afterPlaces) {
                if (e.getDispoTnr().isBefore(meilleur.getDispoTnr())) {
                    meilleur = e;
                }
            }
            return meilleur;
        }

        // 5) Random si égalité
        return afterPlaces.get(new Random().nextInt(afterPlaces.size()));
    }

    // ===================== ORDRE DEPOT =====================

    private List<Reservation> trierParProximiteTnr(List<Reservation> reservations, Hotel tnr) {

        // Règle : "la plus proche de TNR d'abord"
        // -> on trie par distance TNR -> hotel

        List<Reservation> copy = new ArrayList<>(reservations);
        copy.sort(Comparator.comparingDouble(r -> distanceKm(tnr, r.getHotel())));
        return copy;
    }

    // ===================== DUREE + KM =====================

    private int calculerDureeTourneeMinutes(Hotel tnr, List<Reservation> depots, double vitesseKmH) {

        // Calcul durée :
        // - kmTournee = TNR -> H1 -> H2 -> ... -> Hn -> TNR
        // - minutes = (km / vitesseKmH) * 60

        double km = calculerKmTournee(tnr, depots);
        double minutes = (km / vitesseKmH) * 60.0;

        return (int) Math.ceil(minutes);
    }

    private double calculerKmTournee(Hotel tnr, List<Reservation> depots) {

        if (depots.isEmpty()) return 0.0;

        double km = 0.0;

        km += distanceKm(tnr, depots.get(0).getHotel());

        for (int i = 0; i < depots.size() - 1; i++) {
            km += distanceKm(depots.get(i).getHotel(), depots.get(i + 1).getHotel());
        }

        km += distanceKm(depots.get(depots.size() - 1).getHotel(), tnr);

        return km;
    }

    private double distanceKm(Hotel a, Hotel b) {

        // On cherche distance (a,b) sinon (b,a)
        // => ta table distance peut être à sens unique, mais le code gère l'inversion.

        if (a == null || b == null) throw new RuntimeException("Hotel null dans distance");
        if (a.getId() == b.getId()) return 0.0;

        return distanceRepo.findByHotel1AndHotel2(a, b)
                .map(Distance::getDistanceKm)
                .orElseGet(() -> distanceRepo.findByHotel1AndHotel2(b, a)
                        .map(Distance::getDistanceKm)
                        .orElseThrow(() -> new RuntimeException(
                                "Distance introuvable entre " + a.getNom() + " et " + b.getNom()
                        ))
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

    // ===================== GROUPE => 1 VOITURE ou SPLIT =====================

    private List<TrajetDTO> traiterGroupe(List<Reservation> group, Hotel tnr, double vitesseKmH,
                                         List<EtatVehicule> etats, LocalDateTime heureGroupe) {

        // Si une voiture peut prendre tout le groupe => 1 trajet
        // Sinon => split (plus grand d'abord)

        List<TrajetDTO> result = new ArrayList<>();

        int total = totalPassagers(group);

        if (existeVehiculePourTotal(total, etats)) {

            // Mettre tout le groupe dans une seule voiture
            List<Reservation> depots = trierParProximiteTnr(group, tnr);

            EtatVehicule etat = choisirVehicule(total, depots.get(0).getHotel(), tnr, etats, heureGroupe);

            TrajetDTO trajet = creerTrajet(etat, depots, tnr, vitesseKmH, heureGroupe);
            result.add(trajet);
            return result;
        }

        // Sinon split
        result.addAll(splitGroupe(group, tnr, vitesseKmH, etats, heureGroupe));
        return result;
    }

    private boolean existeVehiculePourTotal(int totalPassagers, List<EtatVehicule> etats) {
        for (EtatVehicule e : etats) {
            if (e.getVehicule().getNbrPlaces() >= totalPassagers) return true;
        }
        return false;
    }

    // ===================== SPLIT =====================

    private List<TrajetDTO> splitGroupe(List<Reservation> group, Hotel tnr, double vitesseKmH,
                                       List<EtatVehicule> etats, LocalDateTime heureGroupe) {

        // Cas : aucune voiture ne peut prendre tout le groupe.
        //
        // Règle :
        // - On prend la réservation avec le plus de passagers
        // - On choisit une voiture pour elle
        // - Si places restantes : on ajoute les autres réservations compatibles,
        //   en commençant toujours par les plus grandes restantes.

        List<TrajetDTO> trajets = new ArrayList<>();

        List<Reservation> reste = new ArrayList<>(group);
        reste.sort((a, b) -> Integer.compare(b.getNbrpersonnes(), a.getNbrpersonnes()));

        while (!reste.isEmpty()) {

            Reservation leader = reste.remove(0);
            int besoin = leader.getNbrpersonnes();

            EtatVehicule etat = choisirVehicule(besoin, leader.getHotel(), tnr, etats, heureGroupe);

            int placesRestantes = etat.getVehicule().getNbrPlaces() - besoin;

            List<Reservation> dansCetteVoiture = new ArrayList<>();
            dansCetteVoiture.add(leader);

            // Remplissage : du plus grand restant au plus petit restant
            for (int i = 0; i < reste.size(); ) {

                Reservation r = reste.get(i);

                if (r.getNbrpersonnes() <= placesRestantes) {
                    dansCetteVoiture.add(r);
                    placesRestantes -= r.getNbrpersonnes();
                    reste.remove(i);
                } else {
                    i++;
                }
            }

            List<Reservation> depots = trierParProximiteTnr(dansCetteVoiture, tnr);

            TrajetDTO trajet = creerTrajet(etat, depots, tnr, vitesseKmH, heureGroupe);
            trajets.add(trajet);
        }

        return trajets;
    }

    // ===================== CREATION TRAJET =====================

    private TrajetDTO creerTrajet(EtatVehicule etat, List<Reservation> depots,
                                 Hotel tnr, double vitesseKmH, LocalDateTime heureGroupe) {

        // Règle : disponibilité véhicule
        // - depart réel = max(heure du groupe, dispoTnr du véhicule)
        // - retourTnr = depart + durée
        // - ensuite, le véhicule devient indisponible jusqu'à retourTnr

        LocalDateTime depart = maxDate(heureGroupe, etat.getDispoTnr());

        int dureeMin = calculerDureeTourneeMinutes(tnr, depots, vitesseKmH);
        LocalDateTime retourTnr = depart.plusMinutes(dureeMin);

        // km pour "minimum trajet"
        double kmTournee = calculerKmTournee(tnr, depots);

        // Mise à jour :
        // - dispo du véhicule (heure où il revient au TNR)
        // - km total parcourus (pour le critère "minimum trajet")
        etat.setDispoTnr(retourTnr);
        etat.ajouterKm(kmTournee);

        Vehicule v = etat.getVehicule();
        String carburant = (v.getCarburant() != null) ? v.getCarburant().getNom() : null;

        int places = v.getNbrPlaces();

        List<ReservationDTO> depotsDTO = new ArrayList<>();
        for (Reservation r : depots) depotsDTO.add(convertirReservation(r));

        return new TrajetDTO(
                v.getNumero(),
                carburant,
                depart,
                retourTnr,
                dureeMin,
                places,
                depotsDTO
        );
    }
}
