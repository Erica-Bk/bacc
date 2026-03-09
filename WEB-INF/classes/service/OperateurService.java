package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connexion.DatabaseConnection;
import model.Operateur;

public class OperateurService {
    private static Connection conn;
    
    static {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            System.err.println("Failed to initialize database connection: " + e.getMessage());
            throw new ExceptionInInitializerError("Database connection failed: " + e.getMessage());
        }
    }
    
    OperateurService() {
    }

    public static List<Operateur> list() throws Exception {
        List<Operateur> operateurs = new ArrayList<>();
        String sql = "SELECT id, nom FROM operateurs ORDER BY id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Operateur operateur = new Operateur();
                operateur.setId(rs.getInt("id"));
                operateur.setNom(rs.getString("nom"));
                operateurs.add(operateur);
            }
        } catch (Exception e) {
            throw e;
        }
        
        return operateurs;
    }
    
    public static Operateur getOperateur(int id) throws Exception {
        Operateur operateur = null;
        String sql = "SELECT id, nom FROM operateurs WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    operateur = new Operateur();
                    operateur.setId(rs.getInt("id"));
                    operateur.setNom(rs.getString("nom"));
                }
            }
        } catch (Exception e) {
            throw e;
        }
        
        return operateur;
    }
}
