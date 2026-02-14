package com.example.controller;

import com.example.service.CarburantService;
import com.example.service.VehiculeService;


import com.example.entity.Carburant;
import com.example.entity.Vehicule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class VehiculeController {

    @Autowired
    private VehiculeService vehiculeService;

    @Autowired
    private CarburantService carburantService;

    @GetMapping("/vehicule/list")
    public ModelAndView listVehicules() {
        ModelAndView mv = new ModelAndView("vehicule/liste");
        List<Vehicule> vehicules = vehiculeService.findAll();
        mv.addObject("listes", vehicules);
        return mv;
    }

    @GetMapping("/vehicule/details/{id}")
    public ModelAndView showDetails(@PathVariable int id) {
        ModelAndView mv = new ModelAndView("vehicule/detail-vehicule");
        
        Vehicule vehicule = vehiculeService.findById(id);
        
        if (vehicule != null) {
            mv.addObject("vehicule", vehicule);
        } else {
            mv.setViewName("redirect:/vehicule/list");
            mv.addObject("error", "Véhicule non trouvé");
        }
        
        return mv;
    }

    @GetMapping("/vehicule/ajout-vehicule")
    public ModelAndView showAddForm() {
        ModelAndView mv = new ModelAndView("vehicule/ajout-vehicule");
        
        mv.addObject("vehicule", new Vehicule());
        
        List<Carburant> carburants = carburantService.findAll();
        mv.addObject("carburants", carburants);
        
        return mv;
    }

    @PostMapping("/vehicule/ajouter")
    public ModelAndView addVehicule(@ModelAttribute Vehicule vehicule, 
                                    RedirectAttributes redirectAttributes) {
        ModelAndView mv = new ModelAndView();
        
        try {
            vehiculeService.save(vehicule);
            
            redirectAttributes.addFlashAttribute("success", "Véhicule ajouté avec succès !");
            
            mv.setViewName("redirect:/vehicule/list");
            
        } catch (Exception e) {
            mv.setViewName("vehicule/ajout-vehicule");
            mv.addObject("vehicule", vehicule);
            mv.addObject("carburants", carburantService.findAll());
            mv.addObject("error", "Erreur lors de l'ajout : " + e.getMessage());
        }
        
        return mv;
    }

    // @PostMapping("/vehicule/modifier/{id}")
    // public ModelAndView updateVehicule(@PathVariable int id,
    //                                    @Valid @ModelAttribute Vehicule vehicule,
    //                                    BindingResult bindingResult,
    //                                    RedirectAttributes redirectAttributes) {
    //     ModelAndView mv = new ModelAndView();
        
    //     vehicule.setId(id);
        
    //     if (bindingResult.hasErrors()) {
    //         mv.setViewName("vehicule/modifier-vehicule");
    //         mv.addObject("carburants", carburantService.findAll());
    //         return mv;
    //     }
        
    //     try {
    //         vehiculeService.save(vehicule);
    //         redirectAttributes.addFlashAttribute("success", "Véhicule modifié avec succès !");
    //         mv.setViewName("redirect:/vehicule/list");
    //     } catch (Exception e) {
    //         mv.setViewName("vehicule/modifier-vehicule");
    //         mv.addObject("vehicule", vehicule);
    //         mv.addObject("carburants", carburantService.findAll());
    //         mv.addObject("error", "Erreur lors de la modification : " + e.getMessage());
    //     }
        
    //     return mv;
    // }

    // @GetMapping("/vehicule/modifier/{id}")
    // public ModelAndView showEditForm(@PathVariable int id) {
    //     ModelAndView mv = new ModelAndView("vehicule/modifier-vehicule");
        
    //     Vehicule vehicule = vehiculeService.findById(id);
        
    //     if (vehicule != null) {
    //         mv.addObject("vehicule", vehicule);
    //         mv.addObject("carburants", carburantService.findAll());
    //     } else {
    //         mv.setViewName("redirect:/vehicule/list");
    //         mv.addObject("error", "Véhicule non trouvé");
    //     }
        
    //     return mv;
    // }

    @GetMapping("/vehicule/supprimer/{id}")
    public ModelAndView deleteVehicule(@PathVariable int id,
                                       RedirectAttributes redirectAttributes) {
        ModelAndView mv = new ModelAndView("redirect:/vehicule/list");
        
        try {
            vehiculeService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Véhicule supprimé avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression : " + e.getMessage());
        }
        
        return mv;
    }

}