package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import connexion.DatabaseConnection;
import model.Candidat;
import model.Correcteur;
import model.Matiere;
import model.Note;

public class NoteService {

    private static Connection conn;
    
    static {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            System.err.println("Failed to initialize database connection: " + e.getMessage());
            throw new ExceptionInInitializerError("Database connection failed: " + e.getMessage());
        }
    }
    
    private NoteService() {
    }
    
    public static void save(Note note) throws SQLException {
        String sql = "INSERT INTO notes(note, id_matiere, id_candidat, id_correcteur) VALUES(?, ?, ?, ?)";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setDouble(1, note.getNote());
            stmt.setInt(2, note.getIdMatiere());
            stmt.setInt(3, note.getIdCandidat());
            stmt.setInt(4, note.getIdCorrecteur());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    note.setId(id);
                }
            }
        }
    }
    
    public static void update(Note note) throws SQLException {
        String sql = "UPDATE notes SET note = ?, id_matiere = ?, id_candidat = ?, id_correcteur = ? WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, note.getNote());
            stmt.setInt(2, note.getIdMatiere());
            stmt.setInt(3, note.getIdCandidat());
            stmt.setInt(4, note.getIdCorrecteur());
            stmt.setInt(5, note.getId());
            stmt.executeUpdate();
        }
    }
    
    public static void delete(int id) throws SQLException {
        String sql = "DELETE FROM notes WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    
    public static Note getById(int id) throws SQLException {
        String sql = "SELECT id, note, id_matiere, id_candidat, id_correcteur FROM notes WHERE id = ?";
        Note note = null;
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    note = mapResultSetToNote(rs);
                }
            }
        }
        
        return note;
    }

    public static List<Note> list() throws SQLException {
        List<Note> notes = new ArrayList<>();
        String sql = "SELECT id, note, id_matiere, id_candidat, id_correcteur FROM notes ORDER BY id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                notes.add(mapResultSetToNote(rs));
            }
        }
        
        return notes;
    }

    public static List<Note> listWithDetails() throws Exception {
        List<Note> notes = new ArrayList<>();
        String sql = "SELECT n.id, n.note, n.id_matiere, n.id_candidat, n.id_correcteur, " +
                     "m.nom as matiere_nom, c.nom as candidat_nom, cor.nom as correcteur_nom " +
                     "FROM notes n " +
                     "JOIN matieres m ON n.id_matiere = m.id " +
                     "JOIN candidats c ON n.id_candidat = c.id " +
                     "JOIN correcteurs cor ON n.id_correcteur = cor.id " +
                     "ORDER BY n.id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Note note = new Note();
                note.setId(rs.getInt("id"));
                note.setNote(rs.getDouble("note"));
                note.setIdMatiere(rs.getInt("id_matiere"));
                note.setIdCandidat(rs.getInt("id_candidat"));
                note.setIdCorrecteur(rs.getInt("id_correcteur"));
                
                // Set related objects
                Matiere matiere = new Matiere();
                matiere.setId(rs.getInt("id_matiere"));
                matiere.setNom(rs.getString("matiere_nom"));
                note.setMatiere(matiere);
                
                Candidat candidat = new Candidat();
                candidat.setId(rs.getInt("id_candidat"));
                candidat.setNom(rs.getString("candidat_nom"));
                note.setCandidat(candidat);
                
                Correcteur correcteur = new Correcteur();
                correcteur.setId(rs.getInt("id_correcteur"));
                correcteur.setNom(rs.getString("correcteur_nom"));
                note.setCorrecteur(correcteur);
                
                notes.add(note);
            }
        } catch (Exception e) {
            throw e;
        }
        
        return notes;
    }
    
    public static List<Note> getNotesByCandidat(int idCandidat) throws SQLException {
        List<Note> notes = new ArrayList<>();
        String sql = "SELECT id, note, id_matiere, id_candidat, id_correcteur FROM notes WHERE id_candidat = ? ORDER BY id_matiere";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCandidat);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    notes.add(mapResultSetToNote(rs));
                }
            }
        }
        
        return notes;
    }
    
    public static List<Note> getNotesByMatiere(int idMatiere) throws SQLException {
        List<Note> notes = new ArrayList<>();
        String sql = "SELECT id, note, id_matiere, id_candidat, id_correcteur FROM notes WHERE id_matiere = ? ORDER BY id_candidat";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idMatiere);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    notes.add(mapResultSetToNote(rs));
                }
            }
        }
        
        return notes;
    }

    /*public static List<Note> findByCandidatAndMatiere(Candidat candidat, Matiere matiere) throws SQLException {
        if (candidat == null || matiere == null) {
            return new ArrayList<>();
        }
        return findByCandidatAndMatiere(candidat.getId(), matiere.getId());
    }*/
    
    public static List<Note> findByCandidatAndMatiere(Candidat candidat, Matiere matiere) throws SQLException {
        if (candidat == null || matiere == null) {
            return new ArrayList<>();
        }
        
        List<Note> notes = new ArrayList<>();
        String sql = "SELECT id, note, id_matiere, id_candidat, id_correcteur FROM notes " +
                     "WHERE id_candidat = ? AND id_matiere = ? " +
                     "ORDER BY id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, candidat.getId());
            stmt.setInt(2, matiere.getId());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Note note = new Note();
                    note.setId(rs.getInt("id"));
                    note.setNote(rs.getDouble("note"));
                    note.setIdMatiere(rs.getInt("id_matiere"));
                    note.setIdCandidat(rs.getInt("id_candidat"));
                    note.setIdCorrecteur(rs.getInt("id_correcteur"));
                    notes.add(note);
                }
            }
        }
        
        return notes;
    }
    
    public static List<Note> findByCandidatAndMatiereWithDetails(int idCandidat, int idMatiere) throws SQLException {
        List<Note> notes = new ArrayList<>();
        String sql = "SELECT n.id, n.note, n.id_matiere, n.id_candidat, n.id_correcteur, " +
                     "m.nom as matiere_nom, c.nom as candidat_nom, cor.nom as correcteur_nom " +
                     "FROM notes n " +
                     "JOIN matieres m ON n.id_matiere = m.id " +
                     "JOIN candidats c ON n.id_candidat = c.id " +
                     "JOIN correcteurs cor ON n.id_correcteur = cor.id " +
                     "WHERE n.id_candidat = ? AND n.id_matiere = ? " +
                     "ORDER BY n.id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCandidat);
            stmt.setInt(2, idMatiere);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Note note = new Note();
                    note.setId(rs.getInt("id"));
                    note.setNote(rs.getDouble("note"));
                    note.setIdMatiere(rs.getInt("id_matiere"));
                    note.setIdCandidat(rs.getInt("id_candidat"));
                    note.setIdCorrecteur(rs.getInt("id_correcteur"));
                    
                    // Set related objects
                    Matiere matiere = new Matiere();
                    matiere.setId(rs.getInt("id_matiere"));
                    matiere.setNom(rs.getString("matiere_nom"));
                    note.setMatiere(matiere);
                    
                    Candidat candidat = new Candidat();
                    candidat.setId(rs.getInt("id_candidat"));
                    candidat.setNom(rs.getString("candidat_nom"));
                    note.setCandidat(candidat);
                    
                    Correcteur correcteur = new Correcteur();
                    correcteur.setId(rs.getInt("id_correcteur"));
                    correcteur.setNom(rs.getString("correcteur_nom"));
                    note.setCorrecteur(correcteur);
                    
                    notes.add(note);
                }
            }
        }
        
        return notes;
    }
    
    private static Note mapResultSetToNote(ResultSet rs) throws SQLException {
        Note note = new Note();
        note.setId(rs.getInt("id"));
        note.setNote(rs.getDouble("note"));
        note.setIdMatiere(rs.getInt("id_matiere"));
        note.setIdCandidat(rs.getInt("id_candidat"));
        note.setIdCorrecteur(rs.getInt("id_correcteur"));
        return note;
    }
}