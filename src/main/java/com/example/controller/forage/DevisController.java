package com.example.controller.forage;

import com.example.service.forage.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

import com.example.entity.forage.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DevisController {

    @Autowired
    private DemandeService demandeService;

    @Autowired
    private DetailService detailService;

    @Autowired
    private DevisService devisService;

    @Autowired
    private TypeService typeService;

    @Autowired
    private StatusService statusService;

    @Autowired
    private StatusDemandeService statusDemandeService;

    @GetMapping("/details/list")
    public ModelAndView listDetails() {
        ModelAndView mv = new ModelAndView("forage/liste-details");
        List<Detail> details = detailService.findAll();
        mv.addObject("details", details);
        return mv;
    }

    @GetMapping("/devis/list")
    public ModelAndView listDevis() {
        ModelAndView mv = new ModelAndView("forage/liste-devis");
        List<Detail> devis = detailService.findAll();
        List<Demande> demandes = demandeService.findAll();

        List<String> chiffres = new ArrayList<>();
        for(Demande demande : demandes){
            double chiffre = detailService.getChiffreDAffaireProfessionel(devisService, demande);
            String cs = Double.toString(chiffre);
            
            District diss = new District();
            diss.setNom(cs);
            demande.setDistrict(diss);

            chiffres.add(cs);
        }

        mv.addObject("demandes", demandes);
        return mv;
    }

    @GetMapping("/devis/create")
    public ModelAndView showCreateForm() {
        ModelAndView mv = new ModelAndView("forage/create-devis");
        List<Demande> demandes = demandeService.findAll();
        List<Type> types = typeService.findAll();
        mv.addObject("demandes", demandes);
        mv.addObject("types", types);
        return mv;
    }

    @PostMapping("/devis/insert")
    public ModelAndView insertDemande(@RequestParam("montant[]") List<Double> montants,
                                       @RequestParam("libelle[]") List<String> libelles,
                                       @RequestParam("type") int typeId,
                                       @RequestParam("quantite[]") List<Integer> quantites,
                                       @RequestParam("demande") int demandeId) {
        ModelAndView mv = new ModelAndView("redirect:/devis/create");
        
        try {
            if (montants.size() != libelles.size()) {
                throw new IllegalArgumentException("Montant et libelle arrays doivent être de la même taille");
            }
            
            if (montants.size() != quantites.size()) {
                throw new IllegalArgumentException("Montant et quantite arrays doivent être de la même taille");
            }
            
            Demande demande = demandeService.findById(demandeId);
            if (demande == null) {
                throw new IllegalArgumentException("Demande non existante avec ID: " + demandeId);
            }
            
            Type etudeType = typeService.findById(typeId);
            if (etudeType == null) {
                throw new IllegalArgumentException("Type non existant avec ID: " + typeId);
            }
            
            Devis devis = new Devis();
            devis.setDate(LocalDate.now());
            devis.setDemande(demande);
            devis.setType(etudeType);
            
            devis = devisService.save(devis);
            
            StatusDemande statusDemande = new StatusDemande();
            statusDemande.setDemande(demande);
            statusDemande.setDate(LocalDateTime.now());
            
            List<Status> statuses = statusService.findAll();
            Status createdStatus = null;
            String statusName = "";
            
            if (etudeType.getNom().equals("Etude")) {
                statusName = "Devis Etude Crée";
            } else if (etudeType.getNom().equals("Forage")) {
                statusName = "Devis Forage Crée";
            } else {
                statusName = "Devis Etude Crée";
            }
            
            for(Status s : statuses){
                if(s.getNom().equals(statusName)){
                    createdStatus = s;
                    break;
                }
            }
            
            if (createdStatus != null) {
                statusDemande.setStatus(createdStatus);
                statusDemandeService.save(statusDemande);
            }
            
            LocalDate currentDate = LocalDate.now();
            for(int i = 0; i < montants.size(); i++) {
                Detail detail = new Detail();
                
                double montantOriginal = montants.get(i);
                double montantFinal = montantOriginal;
                if(montantOriginal > 1000000) { 
                    montantFinal = montantOriginal - (montantOriginal * 10 / 100);
                }
                
                detail.setMontant(montantFinal);
                detail.setQuantite(quantites.get(i));
                detail.setNom(libelles.get(i));
                detail.setDevis(devis);
                detail.setDate(currentDate);
                
                detailService.save(detail);
            }
            
            mv.addObject("success", "Devis enregistré avec succès !");
            
        } catch (Exception e) {
            mv.addObject("error", "Erreur: " + e.getMessage());
            mv.setViewName("redirect:/devis/create");
        }
        
        return mv;
    }
    
    @GetMapping("/devis/demande")
    @ResponseBody
    public ResponseEntity<?> getDemandeById(@RequestParam("id") int id) {
        try {
            Demande demande = demandeService.findById(id);
            if (demande == null) {
                throw new IllegalArgumentException("Demande non existante");
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("id", demande.getId());
            response.put("date", demande.getDate());
            
            if (demande.getClient() != null) {
                Map<String, Object> clientInfo = new HashMap<>();
                clientInfo.put("id", demande.getClient().getId());
                try {
                    java.lang.reflect.Field nomField = demande.getClient().getClass().getDeclaredField("nom");
                    nomField.setAccessible(true);
                    clientInfo.put("nom", nomField.get(demande.getClient()));
                } catch (Exception e) {
                    try {
                        java.lang.reflect.Field nameField = demande.getClient().getClass().getDeclaredField("name");
                        nameField.setAccessible(true);
                        clientInfo.put("nom", nameField.get(demande.getClient()));
                    } catch (Exception ex) {
                        clientInfo.put("nom", "Client #" + demande.getClient().getId());
                    }
                }
                response.put("client", clientInfo);
            }
            
            if (demande.getDistrict() != null) {
                Map<String, Object> districtInfo = new HashMap<>();
                districtInfo.put("id", demande.getDistrict().getId());
                try {
                    java.lang.reflect.Field nomField = demande.getDistrict().getClass().getDeclaredField("nom");
                    nomField.setAccessible(true);
                    districtInfo.put("nom", nomField.get(demande.getDistrict()));
                } catch (Exception e) {
                    try {
                        java.lang.reflect.Field nameField = demande.getDistrict().getClass().getDeclaredField("name");
                        nameField.setAccessible(true);
                        districtInfo.put("nom", nameField.get(demande.getDistrict()));
                    } catch (Exception ex) {
                        districtInfo.put("nom", "District #" + demande.getDistrict().getId());
                    }
                }
                response.put("district", districtInfo);
            }
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/details/edit")
    public ModelAndView editDetail(@RequestParam("id") int id) {
        ModelAndView mv = new ModelAndView("forage/edit-detail");
        Detail detail = detailService.findById(id);
        mv.addObject("detail", detail);
        return mv;
    }
    
    @GetMapping("/details/delete")
    public ModelAndView deleteDetail(@RequestParam("id") int id) {
        ModelAndView mv = new ModelAndView("redirect:/devis/list");
        try {
            detailService.deleteById(id);
            mv.addObject("success", "Detail supprimé avec succès !");
        } catch (Exception e) {
            mv.addObject("error", "Erreur suppression detail: " + e.getMessage());
        }
        return mv;
    }

    
    @GetMapping("/devis/{id}")
    public ModelAndView detailsDevis(@PathVariable int id){
        ModelAndView mv = new ModelAndView("forage/liste-details");
        
        try {
            Demande demande = demandeService.findById(id);
            Devis devis = devisService.findByDemandeId(demande.getId());
            
            List<Detail> details = detailService.findByDevis(devis);

            mv.addObject("details", details);
            
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
        }
        
        return mv;
    }
}