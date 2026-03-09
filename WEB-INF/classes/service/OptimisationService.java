package service;

import model.Note;
import model.Condition;

import java.util.ArrayList;
import java.util.List;

public class OptimisationService {

    public OptimisationService(){
    }

    public double optimiser(List<Note> notes, int idMatiere) {
        if (notes == null || notes.isEmpty()) {
            return 0;
        }
        
        if (notes.size() == 1) {
            return notes.get(0).getNote();
        }
        
        List<Condition> conditions = new ArrayList<>();
        ConditionService conditionService = new ConditionService();
        
        try {
            conditions = conditionService.list();
        } catch (Exception e) {
            return maximum(notes);
        }
        
        Condition subjectCondition = null;
        for (Condition condition : conditions) {
            if (condition.getIdMatiere() == idMatiere) {
                subjectCondition = condition;
                break;
            }
        }
        
        if (subjectCondition == null) {
            return maximum(notes);
        }
        
        boolean conditionMet = false;
        for (int i = 0; i < notes.size(); i++) {
            for (int j = i + 1; j < notes.size(); j++) {
                double difference = Math.abs(notes.get(j).getNote() - notes.get(i).getNote());
                
                String operateurSymbole = getOperateurSymbole(subjectCondition);
                String parametreNom = getParametreNom(subjectCondition);
                
                if ("<".equals(operateurSymbole) || "<=".equals(operateurSymbole)) {
                    if (difference < subjectCondition.getChiffre()) {
                        conditionMet = true;
                        break;
                    }
                } else if (">".equals(operateurSymbole) || ">=".equals(operateurSymbole)) {
                    if (difference > subjectCondition.getChiffre()) {
                        conditionMet = true;
                        break;
                    }
                }
            }
            if (conditionMet) break;
        }
        
        if (conditionMet) {
            String parametreNom = getParametreNom(subjectCondition);
            
            if ("Grand".equals(parametreNom) || "Maximum".equals(parametreNom)) {
                return maximum(notes);
            } else if ("Petit".equals(parametreNom) || "Minimum".equals(parametreNom)) {
                return minimum(notes);
            } else if ("Moyenne".equals(parametreNom)) {
                return moyenne(notes);
            }
        } else {
            return notes.get(0).getNote();
        }
        
        return notes.get(0).getNote();
    }
    
    private String getOperateurSymbole(Condition condition) {
        if (condition == null) return "";
        
        if (condition.getOperateur() != null && condition.getOperateur().getNom() != null) {
            return condition.getOperateur().getNom();
        }
        
        if (condition.getIdOperateur() > 0) {
            switch (condition.getIdOperateur()) {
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
        
        if (condition.getIdParametre() > 0) {
            switch (condition.getIdParametre()) {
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
}