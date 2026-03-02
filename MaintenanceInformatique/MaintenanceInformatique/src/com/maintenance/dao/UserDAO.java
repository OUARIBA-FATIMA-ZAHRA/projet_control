/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.maintenance.dao;

import com.maintenance.model.User;

public interface UserDAO {
    // Retourne vrai si les identifiants sont corrects
    public boolean login(String username, String password);
    boolean register(User u);
}