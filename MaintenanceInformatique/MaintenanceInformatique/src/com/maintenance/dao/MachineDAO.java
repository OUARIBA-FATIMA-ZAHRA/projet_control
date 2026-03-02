package com.maintenance.dao;

import com.maintenance.model.Machine;
import java.util.List;

public interface MachineDAO {

    void create(Machine m);
    void update(Machine m);
    void delete(int id);
    Machine findById(int id);
    List<Machine> findAll();

    public Machine findByReference(String refMachine);
}