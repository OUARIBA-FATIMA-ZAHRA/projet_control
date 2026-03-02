package com.maintenance.model;

import java.util.Date;

public class Intervention {

    private int id;
    private Machine machine;
    private Technicien technicien;
    private Date date;
    private int duree;
    private String type;
    private String machine_id;
    private String technicien_id;

    // Constructeur vide
    public Intervention() {
    }

    // Constructeur sans id
    public Intervention(Machine machine, Technicien technicien, Date date, int duree, String type) {
        this.machine = machine;
        this.technicien = technicien;
        this.date = date;
        this.duree = duree;
        this.type = type;
    }

    // Constructeur complet
    public Intervention(int id, Machine machine, Technicien technicien, Date date, int duree, String type) {
        this.id = id;
        this.machine = machine;
        this.technicien = technicien;
        this.date = date;
        this.duree = duree;
        this.type = type;
    }

    // Getters & Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Machine getMachine() {
        return machine;
    }

    public void setMachine(Machine machine) {
        this.machine = machine;
    }

    public Technicien getTechnicien() {
        return technicien;
    }

    public void setTechnicien(Technicien technicien) {
        this.technicien = technicien;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setTechnicien_id(String technicien_id) {
       this.technicien_id = technicien_id ; //To change body of generated methods, choose Tools | Templates.
    }

   public void setMachine_id(String machine_id) {
    this.machine_id = machine_id; 
}
}
