package com.example.controller;

import com.example.service.bacc.*;
import com.example.dto.bacc.NoteDTO;
import com.example.entity.bacc.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;  // Added import
import java.util.List;

@Controller
public class NoteController {

    @Autowired
    private NoteService noteService;

    @Autowired
    private OptimisationService optimisationService;

    @Autowired
    private CandidatService candidatService;

    @Autowired
    private MatiereService matiereService;

    @GetMapping("/note/list")
    public ModelAndView listNotes() {
        ModelAndView mv = new ModelAndView("list");
        List<Note> notes = noteService.findAll();
        mv.addObject("notes", notes);
        return mv;
    }

    @GetMapping("/notes")
    public ModelAndView notes() {
        ModelAndView mv = new ModelAndView("notes");
        List<Candidat> candidats = candidatService.findAll();
        List<Matiere> matieres = matiereService.findAll();

        List<NoteDTO> notesFinal = new ArrayList<>();

        for(Candidat candidat : candidats) {
            for(Matiere matiere : matieres) {
                List<Note> notes = noteService.findByMatiereIdAndCandidatId(matiere.getId(), candidat.getId());
                double valeur = optimisationService.optimiser(notes, matiere.getId());
                NoteDTO note = new NoteDTO(candidat.getNom(), matiere.getNom(), valeur);
                notesFinal.add(note);
            }
        }
        mv.addObject("notes", notesFinal);
        return mv;
    }
}