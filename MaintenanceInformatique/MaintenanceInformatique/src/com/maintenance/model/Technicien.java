package com.maintenance.model;

public class Technicien {

    private int id;
    private String nom;
    private String specialite;
    private String email;

    // Constructeur vide
    public Technicien() {
    }

    // Constructeur sans id (pour insertion)
    public Technicien(String nom, String specialite, String email) {
        this.nom = nom;
        this.specialite = specialite;
        this.email = email;
    }

    // Constructeur complet
    public Technicien(int id, String nom, String specialite, String email) {
        this.id = id;
        this.nom = nom;
        this.specialite = specialite;
        this.email = email;
    }

    // Getters & Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // toString (important pour JComboBox)
    @Override
    public String toString() {
        return nom + " - " + specialite;
    }
}