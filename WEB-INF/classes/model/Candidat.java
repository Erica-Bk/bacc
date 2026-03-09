package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Candidat {
    private int id;
    private String nom;

    public Candidat() {
    }

    public Candidat(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }
    
    public void save(Connection conn) throws Exception {
        String sql = "INSERT INTO candidats(nom) VALUES(?)";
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
    
    public static Candidat getCandidat(Connection conn, int id) throws Exception {
        Candidat candidat = null;
        String sql = "SELECT id, nom FROM candidats WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    candidat = new Candidat();
                    candidat.setId(rs.getInt("id"));
                    candidat.setNom(rs.getString("nom"));
                }
            }
        } catch (Exception e) {
            throw e;
        }
        
        return candidat;
    }

    public void update(Connection conn) throws Exception {
        String sql = "UPDATE candidats SET nom = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, this.nom);
            stmt.setInt(2, this.id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw e;
        }
    }

    public void delete(Connection conn) throws Exception {
        String sql = "DELETE FROM candidats WHERE id = ?";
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