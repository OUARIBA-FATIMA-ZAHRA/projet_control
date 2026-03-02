package com.maintenance.repository;
import com.maintenance.dao.MachineDAO;
import com.maintenance.model.Machine;
import com.maintenance.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MachineDAOImpl implements MachineDAO {

    // ==============================
    // CREATE
    // ==============================
    @Override
    public void create(Machine m) {
        String sql = "INSERT INTO machine(reference, type, etat) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getReference());
            ps.setString(2, m.getType());
            ps.setString(3, m.getEtat());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==============================
    // UPDATE
    // ==============================
    @Override
    public void update(Machine m) {
        String sql = "UPDATE machine SET reference=?, type=?, etat=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getReference());
            ps.setString(2, m.getType());
            ps.setString(3, m.getEtat());
            ps.setInt(4, m.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==============================
    // DELETE
    // ==============================
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM machine WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==============================
    // FIND BY ID
    // ==============================
    @Override
    public Machine findById(int id) {

        String sql = "SELECT * FROM machine WHERE id=?";
        Machine m = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                m = new Machine();
                m.setId(rs.getInt("id"));
                m.setReference(rs.getString("reference"));
                m.setType(rs.getString("type"));
                m.setEtat(rs.getString("etat"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return m;
    }

    // ==============================
    // FIND ALL
    // ==============================
    @Override
    public List<Machine> findAll() {

        List<Machine> list = new ArrayList<>();
        String sql = "SELECT * FROM machine";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Machine m = new Machine();
                m.setId(rs.getInt("id"));
                m.setReference(rs.getString("reference"));
                m.setType(rs.getString("type"));
                m.setEtat(rs.getString("etat"));
                list.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
public Machine findByReference(String reference) {
    Machine m = null;
    String sql = "SELECT * FROM machine WHERE reference = ?"; // Vérifiez que le nom de la colonne est 'reference'
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, reference);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            m = new Machine();
            m.setId(rs.getInt("id"));
            m.setReference(rs.getString("reference"));
        }
    } catch (Exception e) { e.printStackTrace(); }
    return m;
}
}