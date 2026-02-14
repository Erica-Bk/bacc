// package com.example.controller;

// import com.example.dto.OptimisationDTO;
// import com.example.service.OptimisationService;
// import org.springframework.web.bind.annotation.*;

// import java.time.LocalDate;

// @RestController
// @RequestMapping("/api")
// public class OptimisationController {

//     private final OptimisationService optimisationService;

//     public OptimisationController(OptimisationService optimisationService) {
//         this.optimisationService = optimisationService;
//     }

//     @GetMapping("/optimisation")
//     public OptimisationDTO optimisation(@RequestParam("date") LocalDate date) {
//         return optimisationService.optimiser(date);
//     }
// }






// package com.example.controller;

// import com.example.dto.OptimisationDTO;
// import com.example.entity.Reservation;
// import com.example.repository.ReservationRepository;
// import com.example.service.OptimisationService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.servlet.ModelAndView;

// import java.time.LocalDate;
// import java.util.List;

// @Controller
// public class OptimisationController {

//     @Autowired
//     private OptimisationService optimisationService;

//     @Autowired
//     private ReservationRepository reservationRepo;

//     // 1) Page formulaire (choix date)
//     @GetMapping("/optimisation")
//     public ModelAndView pageOptimisation() {
//         ModelAndView mv = new ModelAndView("optimisation/optimisation");

//         mv.addObject("dateDefaut", LocalDate.now().toString());

//         // ✅ envoyer la liste des réservations (toutes)
//         List<Reservation> reservations = reservationRepo.findAll();
//         mv.addObject("reservations", reservations);

//         return mv;
//     }

//     // 2) Page résultat
//     @GetMapping("/optimisation/resultat")
//     public ModelAndView resultat(@RequestParam("date") String dateStr) {

//         ModelAndView mv = new ModelAndView("optimisation/resultatOptimisation");

//         try {
//             LocalDate date = LocalDate.parse(dateStr);

//             OptimisationDTO resultat = optimisationService.optimiser(date);

//             mv.addObject("resultat", resultat);
//             mv.addObject("dateChoisie", dateStr);

//         } catch (Exception e) {
//             // si erreur, on revient sur la page formulaire
//             mv.setViewName("optimisation/optimisation");
//             mv.addObject("dateDefaut", dateStr);
//             mv.addObject("error", "Erreur : " + e.getMessage());
//         }

//         return mv;
//     }

    
// }




package com.example.controller;

import com.example.dto.OptimisationDTO;
import com.example.entity.Reservation;
import com.example.service.OptimisationService;
import com.example.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;
import java.util.List;

@Controller
public class OptimisationController {

    @Autowired
    private OptimisationService optimisationService;

    @Autowired
    private ReservationService reservationService;

    /**
     * Page optimisation :
     * - Si date vide -> afficher toutes les réservations
     * - Si date remplie -> afficher réservations de ce jour
     */
    @GetMapping("/optimisation")
    public ModelAndView pageOptimisation(@RequestParam(value = "date", required = false) String dateStr) {

        ModelAndView mv = new ModelAndView("optimisation/optimisation");

        // date saisie (peut être vide)
        mv.addObject("dateDefaut", dateStr == null ? "" : dateStr);

        List<Reservation> reservations;

        try {
            if (dateStr == null || dateStr.isBlank()) {
                // pas de filtre => toutes les réservations
                reservations = reservationService.findAll();
            } else {
                // filtre => réservations de la date
                LocalDate date = LocalDate.parse(dateStr);
                reservations = reservationService.findByDate(date); // à créer dans ReservationService
            }

            mv.addObject("reservations", reservations);

        } catch (Exception e) {
            // en cas de date invalide etc
            mv.addObject("reservations", reservationService.findAll());
            mv.addObject("error", "Erreur filtre date : " + e.getMessage());
        }

        return mv;
    }

    /**
     * Résultat optimisation :
     * - nécessite une date
     */
    @GetMapping("/optimisation/resultat")
    public ModelAndView resultat(@RequestParam("date") String dateStr) {

        ModelAndView mv = new ModelAndView("optimisation/resultatOptimisation");

        try {
            LocalDate date = LocalDate.parse(dateStr);
            OptimisationDTO resultat = optimisationService.optimiser(date);

            mv.addObject("resultat", resultat);

        } catch (Exception e) {
            // si erreur => retour page optimisation
            mv.setViewName("redirect:/optimisation");
        }

        return mv;
    }
}
