package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Note {
    private int id;
    private double note;
    private int idMatiere;
    private int idCandidat;
    private int idCorrecteur;
    
    private Matiere matiere;
    private Candidat candidat;
    private Correcteur correcteur;

    public Note() {
    }

    public Note(int id, double note, int idMatiere, int idCandidat, int idCorrecteur) {
        this.id = id;
        this.note = note;
        this.idMatiere = idMatiere;
        this.idCandidat = idCandidat;
        this.idCorrecteur = idCorrecteur;
    }
    
    public static Note getNote(Connection conn, int id) throws Exception {
        Note note = null;
        String sql = "SELECT id, note, id_matiere, id_candidat, id_correcteur FROM notes WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    note = new Note();
                    note.setId(rs.getInt("id"));
                    note.setNote(rs.getDouble("note"));
                    note.setIdMatiere(rs.getInt("id_matiere"));
                    note.setIdCandidat(rs.getInt("id_candidat"));
                    note.setIdCorrecteur(rs.getInt("id_correcteur"));
                }
            }
        } catch (Exception e) {
            throw e;
        }
        
        return note;
    }

    public void update(Connection conn) throws Exception {
        String sql = "UPDATE notes SET note = ?, id_matiere = ?, id_candidat = ?, id_correcteur = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, this.note);
            stmt.setInt(2, this.idMatiere);
            stmt.setInt(3, this.idCandidat);
            stmt.setInt(4, this.idCorrecteur);
            stmt.setInt(5, this.id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw e;
        }
    }

    public void delete(Connection conn) throws Exception {
        String sql = "DELETE FROM notes WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, this.id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw e;
        }
    }

    public void setId(int id) {this.id = id;}
    public int getId() {return id;}

    public void setNote(double note) {this.note = note;}
    public double getNote() {return note;}

    public void setIdMatiere(int idMatiere) {this.idMatiere = idMatiere;}
    public int getIdMatiere() {return idMatiere;}

    public void setIdCandidat(int idCandidat) {this.idCandidat = idCandidat;}
    public int getIdCandidat() {return idCandidat;}

    public void setIdCorrecteur(int idCorrecteur) {this.idCorrecteur = idCorrecteur;}
    public int getIdCorrecteur() {return idCorrecteur;}
    
    public void setMatiere(Matiere matiere) {this.matiere = matiere;}
    public Matiere getMatiere() {return matiere;}
    
    public void setCandidat(Candidat candidat) {this.candidat = candidat;}
    public Candidat getCandidat() {return candidat;}
    
    public void setCorrecteur(Correcteur correcteur) {this.correcteur = correcteur;}
    public Correcteur getCorrecteur() {return correcteur;}
}