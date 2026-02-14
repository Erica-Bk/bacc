package com.example.controller;

import com.example.service.ReservationService;
import com.example.service.HotelService;
import com.example.entity.Reservation;
import com.example.entity.Hotel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class ReservationController {

    @Autowired
    private ReservationService reservationService;
    
    @Autowired
    private HotelService hotelService;

    @GetMapping("/reservation/list")
    public ModelAndView listReservations() {
        ModelAndView mv = new ModelAndView("reservation/liste");
        List<Reservation> reservations = reservationService.findAll();
        mv.addObject("reservations", reservations);
        return mv;
    }

    @GetMapping("/reservation/details/{id}")
    public ModelAndView showDetails(@PathVariable int id) {
        ModelAndView mv = new ModelAndView("reservation/detail-reservation");
        
        Reservation reservation = reservationService.findById(id);
        
        if (reservation != null) {
            mv.addObject("reservation", reservation);
        } else {
            mv.setViewName("redirect:/reservation/list");
            mv.addObject("error", "Réservation non trouvée");
        }
        
        return mv;
    }

    @GetMapping("/reservation/ajout-reservation")
    public ModelAndView showAddForm() {
        ModelAndView mv = new ModelAndView("reservation/ajout-reservation");
        
        mv.addObject("reservation", new Reservation());
        
        List<Hotel> hotels = hotelService.findAll();
        mv.addObject("hotels", hotels);
        
        return mv;
    }

    @PostMapping("/reservation/ajouter")
    public ModelAndView addReservation(@ModelAttribute Reservation reservation, 
                                       RedirectAttributes redirectAttributes) {
        ModelAndView mv = new ModelAndView();
        
        try {
            reservationService.save(reservation);
            redirectAttributes.addFlashAttribute("success", "Réservation ajoutée avec succès !");
            mv.setViewName("redirect:/reservation/list");
        } catch (Exception e) {
            mv.setViewName("reservation/ajout-reservation");
            mv.addObject("reservation", reservation);
            mv.addObject("hotels", hotelService.findAll());
            mv.addObject("error", "Erreur lors de l'ajout : " + e.getMessage());
        }
        
        return mv;
    }

    @GetMapping("/reservation/supprimer/{id}")
    public ModelAndView deleteReservation(@PathVariable int id,
                                          RedirectAttributes redirectAttributes) {
        ModelAndView mv = new ModelAndView("redirect:/reservation/list");
        
        try {
            reservationService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Réservation supprimée avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression : " + e.getMessage());
        }
        
        return mv;
    }
}