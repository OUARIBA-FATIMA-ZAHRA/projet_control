package com.maintenance.repository;

import com.maintenance.dao.TechnicienDAO;
import com.maintenance.model.Technicien;
import com.maintenance.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TechnicienDAOImpl implements TechnicienDAO {

    @Override
    public void create(Technicien t) {
        String sql = "INSERT INTO technicien(nom,specialite,email) VALUES(?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getNom());
            ps.setString(2, t.getSpecialite());
            ps.setString(3, t.getEmail());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Technicien> findAll() {
        List<Technicien> list = new ArrayList<>();
        String sql = "SELECT * FROM technicien";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Technicien t = new Technicien();
                t.setId(rs.getInt("id"));
                t.setNom(rs.getString("nom"));
                t.setSpecialite(rs.getString("specialite"));
                t.setEmail(rs.getString("email"));
                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Technicien findById(int id) {
        String sql = "SELECT * FROM technicien WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Technicien t = new Technicien();
                t.setId(rs.getInt("id"));
                t.setNom(rs.getString("nom"));
                t.setSpecialite(rs.getString("specialite"));
                t.setEmail(rs.getString("email"));
                return t;
            }

        } catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void update(Technicien t) {
        String sql = "UPDATE technicien SET nom=?, specialite=?, email=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getNom());
            ps.setString(2, t.getSpecialite());
            ps.setString(3, t.getEmail());
            ps.setInt(4, t.getId());
            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM technicien WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,id);
            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public Technicien trouverParNom(String nomSelectionne) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
public Technicien findByNom(String nom) {
    Technicien t = null;
    String sql = "SELECT * FROM technicien WHERE nom = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        
        ps.setString(1, nom);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            t = new Technicien();
            t.setId(rs.getInt("id"));
            t.setNom(rs.getString("nom"));
            t.setSpecialite(rs.getString("specialite"));
        }
    } catch (Exception e) {
        System.out.println("Erreur findByNom : " + e.getMessage());
    }
    return t;
}
}

