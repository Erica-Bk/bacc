package com.example.controller.forage;

import com.example.service.forage.*;
import com.example.dto.forage.ServiceDTO;
import com.example.entity.forage.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ServiceController {

    @Autowired
    private DemandeService demandeService;

    @Autowired
    private DevisService devisService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private DistrictService districtService;

    /*@GetMapping("/demandes/list")
    public ModelAndView listNotes() {
        ModelAndView mv = new ModelAndView("list");
        List<Note> notes = demandeService.findAll();
        mv.addObject("notes", notes);
        return mv;
    }*/

    @GetMapping("/services")
    public ModelAndView notes() {
        ModelAndView mv = new ModelAndView("forage/services");
        List<Demande> demandes = demandeService.findAll();

        List<ServiceDTO> services = new ArrayList<>();

        for(Demande demande : demandes) {
            Devis devis = devisService.findByDemandeId(demande.getId());
            String status = "Status";
            ServiceDTO note = new ServiceDTO(devis.getDemande().getClient().getNom(), devis.getDemande().getDistrict().getNom(), devis.getType().getNom(), devis.getMontant(), devis.getDate(), status);
            services.add(note);
        }
            
        mv.addObject("services", services);
        return mv;
    }
}