package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connexion.DatabaseConnection;
import model.Candidat;

public class CandidatService {

    private static Connection conn;
    
    static {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            System.err.println("Failed to initialize database connection: " + e.getMessage());
            throw new ExceptionInInitializerError("Database connection failed: " + e.getMessage());
        }
    }

    public static List<Candidat> list() throws Exception {
        List<Candidat> candidats = new ArrayList<>();
        String sql = "SELECT id, nom FROM candidats ORDER BY id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Candidat candidat = new Candidat();
                candidat.setId(rs.getInt("id"));
                candidat.setNom(rs.getString("nom"));
                candidats.add(candidat);
            }
        } catch (Exception e) {
            throw e;
        }
        
        return candidats;
    }
    
}
