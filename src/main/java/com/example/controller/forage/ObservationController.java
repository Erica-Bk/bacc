package com.example.controller.forage;

import com.example.service.forage.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.entity.forage.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class ObservationController {

    @Autowired
    private DemandeService demandeService;

    @Autowired
    private StatusService statusService;

    @Autowired
    private StatusDemandeService statusDemandeService;

    @GetMapping("/historique/{id}")
    public ModelAndView listObservations(@PathVariable int id) {
        ModelAndView mv = new ModelAndView("forage/liste");
        try {
           
            //List<StatusDemande> demandes = statusDemandeService.findAll();

            Demande demande = demandeService.findById(id);
            List<StatusDemande> demandes = statusDemandeService.findAllByDemande(demande);

            mv.addObject("statusDemandes", demandes);
            mv.addObject("success", "..");
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
        }
        
        return mv;
    }

    @GetMapping("/observations/list")
    public ModelAndView listObservations() {
        ModelAndView mv = new ModelAndView("forage/liste");
        try {
           
            List<StatusDemande> demandes = statusDemandeService.findAll();

            mv.addObject("statusDemandes", demandes);
            mv.addObject("success", "..");
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
        }
        
        return mv;
    }

    @GetMapping("/error")
    public ModelAndView listeObservations() {
        ModelAndView mv = new ModelAndView("forage/liste");

        return mv;
    }

    @GetMapping("/observations/create")
    public ModelAndView showCreateForm() {
        ModelAndView mv = new ModelAndView("forage/create-observation");
        
        List<Demande> demandes = demandeService.findAll();
        mv.addObject("demandes", demandes);
        
        List<Status> status = statusService.findAll();
        mv.addObject("status", status);
        
        return mv;
    }
    
    @GetMapping("/observations/update/{id}")
    public ModelAndView modifyObservation(@PathVariable int id){
        ModelAndView mv = new ModelAndView("forage/update-observation");
        
        try {
            StatusDemande sd = statusDemandeService.findById(id);
            
            List<Demande> demandes = demandeService.findAll();
            List<Status> statusList = statusService.findAll();
            
            mv.addObject("statusDemande", sd);
            mv.addObject("demande", sd.getDemande());
            mv.addObject("date", sd.getDate());
            mv.addObject("observation", sd.getObservation());
            mv.addObject("status", sd.getStatus());
            mv.addObject("demandes", demandes);
            mv.addObject("statusList", statusList);
            
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
        }
        
        return mv;
    }

    @PostMapping("/observations/update")
    public ModelAndView updateObservation(@RequestParam("id") int id,
                                        @RequestParam("demande") int demandeId,
                                        @RequestParam("status") int statusId,
                                        @RequestParam("statusInitial") int statusInitialId,
                                        @RequestParam("date") String date,
                                        @RequestParam("observation") String observation){
        ModelAndView mv = new ModelAndView("redirect:/observations/list");
        
        try {
            Demande demande = demandeService.findById(demandeId);
            Status updatedStatus = statusService.findById(statusId);
            Status statusInitial = statusService.findById(statusInitialId);
            
            if (updatedStatus.getId() != statusInitial.getId()) {
                StatusDemande updatedStatusDemande = new StatusDemande();
                updatedStatusDemande.setDemande(demande);
                updatedStatusDemande.setDate(LocalDateTime.parse(date));
                updatedStatusDemande.setObservation(observation);
                updatedStatusDemande.setStatus(updatedStatus);
                
                statusDemandeService.save(updatedStatusDemande);
                mv.addObject("success", "Observation modifier");
            } else {
                StatusDemande statusDemandeInitial = statusDemandeService.findById(id);
                statusDemandeInitial.setDemande(demande);
                statusDemandeInitial.setDate(LocalDateTime.parse(date));
                statusDemandeInitial.setObservation(observation);
                statusDemandeInitial.setStatus(statusInitial);
                
                statusDemandeService.update(statusDemandeInitial);
                mv.addObject("success", "Observation modifier");
            }
            
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
            mv.setViewName("redirect:/observations/update/" + id);
        }
        
        return mv;
    }

    @PostMapping("/observations/insert")
    public ModelAndView insertObservation(@RequestParam("demande") int demandeId,
                                    @RequestParam("status") int statusId,
                                    @RequestParam("observation") String observation){
        ModelAndView mv = new ModelAndView("redirect:/observations/list");
        
        try {
            Demande demande = demandeService.findById(demandeId);
            Status status = statusService.findById(statusId);
            
            StatusDemande statusDemande = new StatusDemande();
            statusDemande.setDemande(demande);
            statusDemande.setDate(LocalDateTime.now());
            statusDemande.setStatus(status);
            statusDemande.setObservation(observation);
            
            statusDemandeService.save(statusDemande);
            
            mv.addObject("success", "Observation cree");
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
            mv.setViewName("redirect:/observations/create");
        }
        
        return mv;
    }


    @GetMapping("/observations/delete/{id}")
    public ModelAndView deleteObservation(@PathVariable int id){
        ModelAndView mv = new ModelAndView("redirect:/observations/list");
        
        try {
            
            statusDemandeService.deleteById(id);
            
            mv.addObject("success", "Observation suprimer");
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
        }
        
        return mv;
    }

}