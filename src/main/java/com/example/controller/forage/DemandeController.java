package com.example.controller.forage;

import com.example.service.forage.*;
import com.example.entity.forage.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class DemandeController {

    @Autowired
    private DemandeService demandeService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private DistrictService districtService;

    @GetMapping("/demandes/list")
    public ModelAndView listDemandes() {
        ModelAndView mv = new ModelAndView("forage/liste-demandes");
        List<Demande> demandes = demandeService.findAll();
        mv.addObject("demandes", demandes);
        return mv;
    }

    @GetMapping("/demandes/create")
    public ModelAndView showCreateForm() {
        ModelAndView mv = new ModelAndView("forage/create-demande");
        
        // Get all clients for dropdown
        List<Client> clients = clientService.findAll();
        mv.addObject("clients", clients);
        
        // Get all districts for dropdown
        List<District> districts = districtService.findAll();
        mv.addObject("districts", districts);
        
        return mv;
    }

    @PostMapping("/demandes/insert")
    public ModelAndView insertDemande(@RequestParam("client") int clientId,
                                       @RequestParam("district") int districtId,
                                       @RequestParam("date") String date) {
        ModelAndView mv = new ModelAndView("redirect:/demandes/list");
        
        try {
            // Create new demande
            Demande demande = new Demande();
            
            // Set client
            Client client = clientService.findById(clientId);
            demande.setClient(client);
            
            // Set district
            District district = districtService.findById(districtId);
            demande.setDistrict(district);
            
            // Set date
            demande.setDate(java.sql.Date.valueOf(date));
            
            // Save demande
            demandeService.save(demande);
            
            mv.addObject("success", "Demande created successfully!");
        } catch (Exception e) {
            mv.addObject("error", "Error creating demande: " + e.getMessage());
            // If error, redirect back to create form
            mv.setViewName("redirect:/demandes/create");
        }
        
        return mv;
    }
}