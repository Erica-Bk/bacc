package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Matiere {
    private int id;
    private String nom;

    public Matiere() {
    }

    public Matiere(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }
    
    public void save(Connection conn) throws Exception {
        String sql = "INSERT INTO matieres(nom) VALUES(?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, this.nom);
            stmt.executeUpdate();

            ResultSet generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                this.id = generatedKeys.getInt(1);
            }
        } catch (Exception e){
            throw e;
        }
    }
    
    public static Matiere getMatiere(Connection conn, int id) throws Exception {
        Matiere matiere = null;
        String sql = "SELECT id, nom FROM matieres WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    matiere = new Matiere();
                    matiere.setId(rs.getInt("id"));
                    matiere.setNom(rs.getString("nom"));
                }
            }
        } catch (Exception e) {
            throw e;
        }
        
        return matiere;
    }

    public void update(Connection conn) throws Exception {
        String sql = "UPDATE matieres SET nom = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, this.nom);
            stmt.setInt(2, this.id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw e;
        }
    }

    public void delete(Connection conn) throws Exception {
        String sql = "DELETE FROM matieres WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, this.id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw e;
        }
    }

    public void setId(int id) {this.id = id;}
    public int getId() {return id;}

    public void setNom(String nom) {this.nom = nom;}
    public String getNom() {return nom;}
}