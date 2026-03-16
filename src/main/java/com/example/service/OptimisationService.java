package com.example.service;

import com.example.dto.*;
import com.example.entity.*;
import com.example.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class OptimisationService {

    private final NoteRepository noteRepo;
    private final ConditionRepository conditionRepo;
    private final MatiereRepository matiereRepo;
    private final OperateurRepository operateurRepo;
    private final ParametreRepository parametreRepo;

    public OptimisationService(NoteRepository noteRepo,
                               ConditionRepository conditionRepo,
                               MatiereRepository matiereRepo,
                               OperateurRepository operateurRepo,
                               ParametreRepository parametreRepo) {
        this.noteRepo = noteRepo;
        this.conditionRepo = conditionRepo;
        this.matiereRepo = matiereRepo;
        this.operateurRepo = operateurRepo;
        this.parametreRepo = parametreRepo;
    }

    public double optimiser(List<Note> notes, int idMatiere) {

        if (notes == null || notes.isEmpty()) {
            return 0;
        }
        
        if (notes.size() == 1) {
            return notes.get(0).getNote();
        }
        
        // Fixed: Use repository instead of creating service with new
        List<Condition> conditions = conditionRepo.findAll();
        
        List<Condition> subjectConditions = new ArrayList<>();
        for (Condition condition : conditions) {
            if (condition.getMatiere().getId() == idMatiere) {
                subjectConditions.add(condition);
            }
        }
        
        if (subjectConditions.isEmpty()) {
            return moyenne(notes);
        }
        
        for (Condition subjectCondition : subjectConditions) {
            boolean conditionMet = checkCondition(notes, subjectCondition);
            String parametreNom = getParametreNom(subjectCondition);
            
            if (conditionMet) {
                if ("Grand".equals(parametreNom) || "Maximum".equals(parametreNom)) {
                    return maximum(notes);
                } else if ("Petit".equals(parametreNom) || "Minimum".equals(parametreNom)) {
                    return minimum(notes);
                } else if ("Moyenne".equals(parametreNom)) {
                    return moyenne(notes);
                }
            }
        }
        
        return moyenne(notes);
    }
    
    private boolean checkCondition(List<Note> notes, Condition condition) {
        if (notes.size() < 2) return false;
        
        String operateurSymbole = getOperateurSymbole(condition);
        double equart = condition.getChiffre();
        
        double diff = difference(notes);
        
        if ("<".equals(operateurSymbole)) {
            return diff < equart;
        } else if ("<=".equals(operateurSymbole)) {
            return diff <= equart;
        } else if (">".equals(operateurSymbole)) {
            return diff > equart;
        } else if (">=".equals(operateurSymbole)) {
            return diff >= equart;
        }
        
        return false;
    }
    
    private String getOperateurSymbole(Condition condition) {
        if (condition == null) return "";
        
        if (condition.getOperateur() != null && condition.getOperateur().getNom() != null) {
            return condition.getOperateur().getNom();
        }
        
        // Fixed: Added null check
        if (condition.getOperateur() != null && condition.getOperateur().getId() > 0) {
            switch (condition.getOperateur().getId()) {
                case 1: return ">";
                case 2: return "<";
                case 3: return "<=";
                case 4: return ">=";
                default: return "";
            }
        }
        
        return "";
    }
    
    private String getParametreNom(Condition condition) {
        if (condition == null) return "";
        
        if (condition.getParametre() != null && condition.getParametre().getNom() != null) {
            return condition.getParametre().getNom();
        }
        
        // Fixed: Added null check
        if (condition.getParametre() != null && condition.getParametre().getId() > 0) {
            switch (condition.getParametre().getId()) {
                case 1: return "Petit";
                case 2: return "Grand";
                case 3: return "Moyenne";
                default: return "";
            }
        }
        
        return "";
    }
    
    public double moyenne(List<Note> notes) {
        if (notes == null || notes.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Note note : notes) {
            sum += note.getNote();
        }
        return sum / notes.size();
    }
    
    public double minimum(List<Note> notes) {
        if (notes == null || notes.isEmpty()) {
            return 0;
        }
        
        double min = notes.get(0).getNote();
        for (Note note : notes) {
            if (note.getNote() < min) {
                min = note.getNote();
            }
        }
        return min;
    } 
    
    public double maximum(List<Note> notes) {
        if (notes == null || notes.isEmpty()) {
            return 0;
        }
        double max = notes.get(0).getNote();
        for (Note note : notes) {
            if (note.getNote() > max) {
                max = note.getNote();
            }
        }
        return max;
    }

    public double difference(List<Note> notes) {
        if (notes == null || notes.isEmpty()) {
            return 0;
        }
        if(notes.size() == 1){
            return 0;
        }
    
        double difference = 0;
    
        for (int i = 0; i < notes.size() - 1; i++) {
            for (int j = i + 1; j < notes.size(); j++) {
                Note n1 = notes.get(i);
                Note n2 = notes.get(j);

                difference += Math.abs(n1.getNote() - n2.getNote());
            }
        }
        return difference;
    }
}