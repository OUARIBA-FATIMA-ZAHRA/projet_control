package com.maintenance.dao;

import com.maintenance.model.Intervention;
import java.util.List;

public interface InterventionDAO {
    void create(Intervention i);
    List<Intervention> findAll();
    Intervention findById(int id);
    void update(Intervention i);
    void delete(int id);
}
