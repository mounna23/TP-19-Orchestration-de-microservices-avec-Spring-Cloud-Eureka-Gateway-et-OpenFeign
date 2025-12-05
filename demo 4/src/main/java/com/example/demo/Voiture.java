package com.example.demo;

import jakarta.persistence.*;

@Entity
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marque;
    private String matricule;
    private String model;
    private Long clientId; // Stocke seulement l'ID du client

    // Constructeur
    public Voiture(String marque, String matricule, String model, Long clientId) {
        this.marque = marque;
        this.matricule = matricule;
        this.model = model;
        this.clientId = clientId;
    }

    // Constructeur par défaut
    public Voiture() {
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    @Override
    public String toString() {
        return "Voiture{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", matricule='" + matricule + '\'' +
                ", model='" + model + '\'' +
                ", clientId=" + clientId +
                '}';
    }
}