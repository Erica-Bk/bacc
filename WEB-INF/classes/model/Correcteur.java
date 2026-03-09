package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Correcteur {
    private int id;
    private String nom;

    public Correcteur() {
    }

    public Correcteur(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }
    
    public void save(Connection conn) throws Exception {
        String sql = "INSERT INTO correcteurs(nom) VALUES(?)";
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

    public static List<Correcteur> list(Connection conn) throws Exception {
        List<Correcteur> correcteurs = new ArrayList<>();
        String sql = "SELECT id, nom FROM correcteurs ORDER BY id";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Correcteur correcteur = new Correcteur();
                correcteur.setId(rs.getInt("id"));
                correcteur.setNom(rs.getString("nom"));
                correcteurs.add(correcteur);
            }
        } catch (Exception e) {
            throw e;
        }
        
        return correcteurs;
    }
    
    public static Correcteur getCorrecteur(Connection conn, int id) throws Exception {
        Correcteur correcteur = null;
        String sql = "SELECT id, nom FROM correcteurs WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    correcteur = new Correcteur();
                    correcteur.setId(rs.getInt("id"));
                    correcteur.setNom(rs.getString("nom"));
                }
            }
        } catch (Exception e) {
            throw e;
        }
        
        return correcteur;
    }

    public void update(Connection conn) throws Exception {
        String sql = "UPDATE correcteurs SET nom = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, this.nom);
            stmt.setInt(2, this.id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw e;
        }
    }

    public void delete(Connection conn) throws Exception {
        String sql = "DELETE FROM correcteurs WHERE id = ?";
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