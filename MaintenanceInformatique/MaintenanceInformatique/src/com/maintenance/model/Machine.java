package com.maintenance.model;

public class Machine {

    private int id;
    private String reference;
    private String type;
    private String etat;

    // 🔹 Constructeur vide (obligatoire)
    public Machine() {
    }

    // 🔹 Constructeur sans id (pour insertion en base)
    public Machine(String reference, String type, String etat) {
        this.reference = reference;
        this.type = type;
        this.etat = etat;
    }

    // 🔹 Constructeur complet
    public Machine(int id, String reference, String type, String etat) {
        this.id = id;
        this.reference = reference;
        this.type = type;
        this.etat = etat;
    }

    // =============================
    // Getters & Setters
    // =============================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    // 🔹 Important pour affichage dans JTable ou JComboBox
    @Override
    public String toString() {
        return reference + " (" + type + ")";
    }
}