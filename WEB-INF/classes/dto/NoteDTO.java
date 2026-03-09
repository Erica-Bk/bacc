package dto;

public class NoteDTO {
    private int id;
    private String candidat;
    private String matiere;
    private double note;
    private double optimizedValue;

    public NoteDTO() {}

    public NoteDTO(int id, String candidat, String matiere, double note, double optimizedValue) {
        this.id = id;
        this.candidat = candidat;
        this.matiere = matiere;
        this.note = note;
        this.optimizedValue = optimizedValue;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCandidat() { return candidat; }
    public void setCandidat(String candidat) { this.candidat = candidat; }

    public String getMatiere() { return matiere; }
    public void setMatiere(String matiere) { this.matiere = matiere; }

    public double getNote() { return note; }
    public void setNote(double note) { this.note = note; }

    public double getOptimizedValue() { return optimizedValue; }
    public void setOptimizedValue(double optimizedValue) { this.optimizedValue = optimizedValue; }
}