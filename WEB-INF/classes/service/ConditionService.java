package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connexion.DatabaseConnection;
import model.Condition;

public class ConditionService {
    private static Connection conn;
    
    static {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            System.err.println("Failed to initialize database connection: " + e.getMessage());
            throw new ExceptionInInitializerError("Database connection failed: " + e.getMessage());
        }
    }
    
    public ConditionService() {
    }
    
    public static Condition getCondition(int id) throws Exception {
        Condition condition = null;
        String sql = "SELECT id, chiffre, id_matiere, id_parametre, id_operateur FROM conditions WHERE id_matiere = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    condition = new Condition();
                    condition.setId(rs.getInt("id"));
                    condition.setChiffre(rs.getInt("chiffre"));
                    condition.setIdMatiere(rs.getInt("id_matiere"));
                    condition.setIdParametre(rs.getInt("id_parametre"));
                    condition.setIdOperateur(rs.getInt("id_operateur"));
                }
            }
        } catch (Exception e) {
            throw e;
        }
        
        return condition;
    }

    public List<Condition> list() throws Exception {
        List<Condition> conditions = new ArrayList<>();
        String sql = "SELECT id, chiffre, id_matiere, id_parametre, id_operateur FROM conditions ORDER BY id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Condition condition = new Condition();
                condition.setId(rs.getInt("id"));
                condition.setChiffre(rs.getInt("chiffre"));
                condition.setIdMatiere(rs.getInt("id_matiere"));
                condition.setIdParametre(rs.getInt("id_parametre"));
                condition.setIdOperateur(rs.getInt("id_operateur"));
                conditions.add(condition);
            }
        } catch (Exception e) {
            throw e;
        }
        
        return conditions;
    }
    
}