package com.maintenance.dao;

import com.maintenance.model.Technicien;
import java.util.List;

public interface TechnicienDAO {
    void create(Technicien t);
    List<Technicien> findAll();
    Technicien findById(int id);
    void update(Technicien t);
    void delete(int id);

    public Technicien findByNom(String nomTech);
}
