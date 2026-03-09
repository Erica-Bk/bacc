package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connexion.DatabaseConnection;
import model.Matiere;

public class MatiereService {
    

    private static Connection conn;
    
    static {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            System.err.println("Failed to initialize database connection: " + e.getMessage());
            throw new ExceptionInInitializerError("Database connection failed: " + e.getMessage());
        }
    }
    
    private MatiereService() {
    }

    public static List<Matiere> list() throws Exception {
        List<Matiere> matieres = new ArrayList<>();
        String sql = "SELECT id, nom FROM matieres ORDER BY id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Matiere matiere = new Matiere();
                matiere.setId(rs.getInt("id"));
                matiere.setNom(rs.getString("nom"));
                matieres.add(matiere);
            }
        } catch (Exception e) {
            throw e;
        }
        
        return matieres;
    }
}
