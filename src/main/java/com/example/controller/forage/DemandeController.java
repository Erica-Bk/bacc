package com.example.controller.forage;

import com.example.service.forage.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.dto.forage.DemandeDTO;
import com.example.entity.forage.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DemandeController {

    @Autowired
    private DemandeService demandeService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private DistrictService districtService;

    @Autowired
    private StatusService statusService;

    @Autowired
    private StatusDemandeService statusDemandeService;

    @GetMapping("/demandes/list")
    public ModelAndView listDemandes() {
        ModelAndView mv = new ModelAndView("forage/liste-demandes");
        List<Demande> demandes = demandeService.findAll();
        
        List<DemandeDTO> demandeDTOs = new ArrayList<>();
        
        for(Demande demande: demandes){
            DemandeDTO demandeDTO = new DemandeDTO();
            
            demandeDTO.setId(demande.getId());
            
            if (demande.getClient() != null) {
                demandeDTO.setClientNom(demande.getClient().getNom());
            } else {
                demandeDTO.setClientNom("N/A");
            }
            
            if (demande.getDistrict() != null) {
                demandeDTO.setDistrictNom(demande.getDistrict().getNom());
            } else {
                demandeDTO.setDistrictNom("N/A");
            }
            
            StatusDemande statusDemande = statusDemandeService.findByDemande(demande);
            if (statusDemande != null) {
                if (statusDemande.getStatus() != null) {
                    demandeDTO.setStatus(statusDemande.getStatus().getNom());
                    demandeDTO.setObservation(statusDemande.getObservation());
                } else {
                    demandeDTO.setStatus("En attente");
                }
                demandeDTO.setDate(statusDemande.getDate());
            } else {
                demandeDTO.setStatus("En attente");
                demandeDTO.setDate(null);
            }
            
            demandeDTOs.add(demandeDTO);
        }
        
        mv.addObject("demandes", demandeDTOs);
        return mv;
    }

    @GetMapping("/demandes/{id}")
    public ModelAndView listDemandesClient(@PathVariable int id) {
        ModelAndView mv = new ModelAndView("forage/liste-demandes");

        Client client = clientService.findById(id);

        List<Demande> demandes = demandeService.findAll();
        
        List<DemandeDTO> demandeDTOs = new ArrayList<>();
        
        for(Demande demande: demandes){
            DemandeDTO demandeDTO = new DemandeDTO();
            
            demandeDTO.setId(demande.getId());
            
            if (demande.getClient() != null) {
                demandeDTO.setClientNom(demande.getClient().getNom());
            } else {
                demandeDTO.setClientNom("N/A");
            }
            
            if (demande.getDistrict() != null) {
                demandeDTO.setDistrictNom(demande.getDistrict().getNom());
            } else {
                demandeDTO.setDistrictNom("N/A");
            }
            
            StatusDemande statusDemande = statusDemandeService.findByDemande(demande);
            if (statusDemande != null) {
                if (statusDemande.getStatus() != null) {
                    demandeDTO.setStatus(statusDemande.getStatus().getNom());
                    demandeDTO.setObservation(statusDemande.getObservation());
                } else {
                    demandeDTO.setStatus("En attente");
                }
                demandeDTO.setDate(statusDemande.getDate());
            } else {
                demandeDTO.setStatus("En attente");
                demandeDTO.setDate(null);
            }
            
            demandeDTOs.add(demandeDTO);
        }
        
        mv.addObject("demandes", demandeDTOs);
        return mv;
    }

    @GetMapping("/demandes/create")
    public ModelAndView showCreateForm() {
        ModelAndView mv = new ModelAndView("forage/create-demande");
        
        List<Client> clients = clientService.findAll();
        mv.addObject("clients", clients);
        
        List<District> districts = districtService.findAll();
        mv.addObject("districts", districts);
        
        return mv;
    }

    @PostMapping("/demandes/insert")
    public ModelAndView insertDemande(@RequestParam("client") int clientId,
                                       @RequestParam("district") int districtId){
        ModelAndView mv = new ModelAndView("redirect:/demandes/list");
        
        try {
            Demande demande = new Demande();
            
            Client client = clientService.findById(clientId);
            demande.setClient(client);
            
            District district = districtService.findById(districtId);
            demande.setDistrict(district);
            
            demande.setDate(LocalDate.now());
            
            demandeService.save(demande);
            
            StatusDemande statusDemande = new StatusDemande();
            statusDemande.setDemande(demande);
            statusDemande.setDate(LocalDateTime.now());
            
            List<Status> statuses = statusService.findAll();
            Status createdStatus = null;
            for(Status s : statuses){
                if(s.getNom().equals("Crée")){
                    createdStatus = s;
                    break;
                }
            }
            
            if (createdStatus != null) {
                statusDemande.setStatus(createdStatus);
                statusDemandeService.save(statusDemande);
            }
            
            mv.addObject("success", "Demande created :3");
        } catch (Exception e) {
            mv.addObject("error", "Error :< [" + e.getMessage() + "]");
            mv.setViewName("redirect:/demandes/create");
        }
        
        return mv;
    }
}