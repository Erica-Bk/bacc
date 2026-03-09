package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connexion.DatabaseConnection;
import model.Parametre;

public class ParametreService {
    private static Connection conn;
    
    static {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            System.err.println("Failed to initialize database connection: " + e.getMessage());
            throw new ExceptionInInitializerError("Database connection failed: " + e.getMessage());
        }
    }
    
    ParametreService() {
    }

    public static List<Parametre> list() throws Exception {
        List<Parametre> parametres = new ArrayList<>();
        String sql = "SELECT id, nom FROM parametres ORDER BY id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Parametre parametre = new Parametre();
                parametre.setId(rs.getInt("id"));
                parametre.setNom(rs.getString("nom"));
                parametres.add(parametre);
            }
        } catch (Exception e) {
            throw e;
        }
        
        return parametres;
    }
    
    public static Parametre getParametre(int id) throws Exception {
        Parametre parametre = null;
        String sql = "SELECT id, nom FROM parametres WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    parametre = new Parametre();
                    parametre.setId(rs.getInt("id"));
                    parametre.setNom(rs.getString("nom"));
                }
            }
        } catch (Exception e) {
            throw e;
        }
        
        return parametre;
    }
    
}
