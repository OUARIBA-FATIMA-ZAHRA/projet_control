/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.maintenance.repository;

import com.maintenance.dao.UserDAO;
import com.maintenance.model.User;
import com.maintenance.util.DBConnection;
import com.maintenance.util.PasswordUtil;
import java.sql.*;

public class UserDAOImpl implements UserDAO {
    

    @Override
    public boolean login(String username, String password) {
        // 1. On cherche par username uniquement pour récupérer le hash stocké
        String sql = "SELECT password FROM user WHERE username = ?";
        
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, username);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hashBDD = rs.getString("password");
                    
                    // 2. On compare le SHA-256 du mot de passe saisi avec celui de la BDD
                    return PasswordUtil.hashPassword(password).equals(hashBDD);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
public boolean register(User u) {

    try {

        Connection con = DBConnection.getConnection();

        String sql =
        "INSERT INTO user(username,password) VALUES(?,?)";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, u.getUsername());

        // ✅ HASH PASSWORD AVANT INSERTION
        String hashedPassword =
                PasswordUtil.hashPassword(u.getPassword());

        ps.setString(2, hashedPassword);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
}
