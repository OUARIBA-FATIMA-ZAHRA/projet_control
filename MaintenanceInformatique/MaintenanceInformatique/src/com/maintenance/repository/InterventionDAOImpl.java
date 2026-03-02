package com.maintenance.repository;

import com.maintenance.dao.InterventionDAO;
import com.maintenance.model.Intervention;
import com.maintenance.model.Machine;
import com.maintenance.model.Technicien;
import com.maintenance.util.DBConnection;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class InterventionDAOImpl implements InterventionDAO {

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Override
  public void create(Intervention i) {
    String sql = "INSERT INTO intervention(machine_id, technicien_id, date, duree, type) VALUES(?,?,?,?,?)";
    
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        // Vérification de sécurité pour éviter le NullPointerException
        if (i.getMachine() == null || i.getTechnicien() == null) {
            System.err.println("Erreur : La machine ou le technicien est nul !");
            return;
        }

        ps.setInt(1, i.getMachine().getId());
        ps.setInt(2, i.getTechnicien().getId());
        // Utilisation directe de java.sql.Date au lieu du formatage String (plus propre pour MySQL)
        ps.setDate(3, new java.sql.Date(i.getDate().getTime()));
        ps.setInt(4, i.getDuree());
        ps.setString(5, i.getType());

        ps.executeUpdate();

    } catch (Exception e) {
        System.out.println("Erreur SQL dans create : " + e.getMessage());
        e.printStackTrace();
    }
    }

    @Override
    public List<Intervention> findAll() {
        List<Intervention> list = new ArrayList<>();
        String sql = "SELECT i.id,i.machine_id,i.technicien_id,i.date,i.duree,i.type, " +
                     "m.reference,m.type as machineType,m.etat,t.nom,t.specialite,t.email " +
                     "FROM intervention i " +
                     "JOIN machine m ON i.machine_id = m.id " +
                     "JOIN technicien t ON i.technicien_id = t.id";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()){
                Machine m = new Machine();
                m.setId(rs.getInt("machine_id"));
                m.setReference(rs.getString("reference"));
                m.setType(rs.getString("machineType"));
                m.setEtat(rs.getString("etat"));

                Technicien t = new Technicien();
                t.setId(rs.getInt("technicien_id"));
                t.setNom(rs.getString("nom"));
                t.setSpecialite(rs.getString("specialite"));
                t.setEmail(rs.getString("email"));

                Intervention inter = new Intervention();
                inter.setId(rs.getInt("id"));
                inter.setMachine(m);
                inter.setTechnicien(t);
                inter.setDate(rs.getDate("date"));
                inter.setDuree(rs.getInt("duree"));
                inter.setType(rs.getString("type"));

                list.add(inter);
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Intervention findById(int id) {
        String sql = "SELECT * FROM intervention WHERE id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Intervention i = new Intervention();
                i.setId(rs.getInt("id"));
                // Pour simplifier, récupérer machine et technicien par DAO séparé
                Machine m = new Machine();
                m.setId(rs.getInt("machine_id"));
                i.setMachine(m);

                Technicien t = new Technicien();
                t.setId(rs.getInt("technicien_id"));
                i.setTechnicien(t);

                i.setDate(rs.getDate("date"));
                i.setDuree(rs.getInt("duree"));
                i.setType(rs.getString("type"));
                return i;
            }

        } catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void update(Intervention i) {
        String sql = "UPDATE intervention SET machine_id=?, technicien_id=?, date=?, duree=?, type=? WHERE id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,i.getMachine().getId());
            ps.setInt(2,i.getTechnicien().getId());
            ps.setString(3,sdf.format(i.getDate()));
            ps.setInt(4,i.getDuree());
            ps.setString(5,i.getType());
            ps.setInt(6,i.getId());
            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM intervention WHERE id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,id);
            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
    
   public List<Intervention> chercherParMachine(String nomMachine) {
    List<Intervention> liste = new ArrayList<>();
    String sql = "SELECT i.* FROM intervention i " +
                 "JOIN machine m ON i.machine_id = m.id " +
                 "WHERE m.nom = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {
        
        pst.setString(1, nomMachine);
        ResultSet rs = pst.executeQuery();
        
        while (rs.next()) {
            Intervention inter = new Intervention();
            inter.setId(rs.getInt("id"));
            inter.setDate(rs.getDate("date"));
            inter.setType(rs.getString("type"));
            // Ajoutez les autres champs selon votre classe Intervention
            liste.add(inter);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return liste;
}
}