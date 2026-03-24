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
public class ClientController {

    @Autowired
    private ClientService clientService;

    @GetMapping("/clients/list")
    public ModelAndView listclients() {
        ModelAndView mv = new ModelAndView("forage/liste-clients");
        List<Client> clients = clientService.findAll();
        mv.addObject("clients", clients);
        return mv;
    }

    @GetMapping("/clients/create")
    public ModelAndView showCreateForm() {
        ModelAndView mv = new ModelAndView("forage/create-client");
        
        return mv;
    }

    
    @PostMapping("/clients/insert")
    public ModelAndView insertclient(@RequestParam("nom") String nom,
                                       @RequestParam("contact") String contact) {
        ModelAndView mv = new ModelAndView("redirect:/demandes/list");
        
        try {
            Client client = new Client();
            client.setNom(nom);
            client.setContact(contact);
            
            clientService.save(client);
            
            mv.addObject("success", "Client created :3");
        } catch (Exception e) {
            mv.addObject("error", "Erreur :< [" + e.getMessage() + "]");
            mv.setViewName("redirect:/clients/create");
        }
        
        return mv;
    }

}