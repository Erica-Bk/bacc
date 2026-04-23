package com.example.controller.forage;

import com.example.service.forage.*;


import com.example.entity.forage.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class DashBoardController {
    @Autowired
    private DevisService devisService;

    @Autowired
    private DetailService detailService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private DemandeService demandeService;

    @Autowired
    private StatusService statusService;

    @Autowired
    private StatusDemandeService statusDemandeService;
    
    @GetMapping("/dashboard")
    public ModelAndView dashboard() {
        ModelAndView mv = new ModelAndView("forage/dashboard");
        try {
           
            List<StatusDemande> statusDemandes = statusDemandeService.findAll();
            List<Client> clients = clientService.findAll();
            List<Devis> devis = devisService.findAll();

            List<Detail> details = detailService.findAll();

            List<Status> status = statusService.findAll();


            mv.addObject("client", clients.size());
            mv.addObject("devis", devis.size());

            double ca = 0;
            for(Detail detail : details){
                ca += detail.getMontant();
            }

            mv.addObject("ca", ca);

            Map<String, Integer> stats = new HashMap<>();
            for (StatusDemande sd : statusDemandes) {
                String nom = sd.getStatus().getNom();

                stats.put(nom, stats.getOrDefault(nom, 0) + 1);
            }

            mv.addObject("status", status);
            mv.addObject("stats", stats);


            mv.addObject("success", "...");
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
        }
        
        return mv;
    }

    
    @GetMapping("/stats/{id}")
    public ModelAndView stats(@PathVariable int id){
        ModelAndView mv = new ModelAndView("forage/stats");
        
        try {
            

            Status status = statusService.findById(id);
            List<StatusDemande> statusDemandes = statusDemandeService.findByStatus(status);

            mv.addObject("statusList", statusDemandes);
            
        } catch (Exception e) {
            mv.addObject("error", "Error: " + e.getMessage());
        }
        
        return mv;
    }
}

