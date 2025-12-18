/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jakartaudbl.jakartamissions.beans;

import com.jakartaudbl.jakartamissions.entities.Lieu;
import com.jakartaudbl.jakartamissions.business.LieuEntrepriseBean;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
@Named(value = "lieuBean")
@RequestScoped
public class LieuBean implements Serializable{

    private int id;
    private String nom;
    private String description;
    private double longitude;
    private double latitude;
    private List<Lieu> lieux = new ArrayList<>();

    @Inject
    private LieuEntrepriseBean lieuEntrepriseBean;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public List<Lieu> getLieux() { return lieuEntrepriseBean.listerTousLesLieux(); }

    public void ajouterLieu() {
        if (nom != null && !nom.isEmpty() && description != null && !description.isEmpty()) {
            if (id != 0) {
                lieuEntrepriseBean.modifierLieu(id, nom, description, latitude, longitude);
                id = 0;
            } else {
                lieuEntrepriseBean.ajouterLieuEntreprise(nom, description, latitude, longitude);
            }
            nom = "";
            description = "";
            latitude = 0;
            longitude = 0;
        }
    }

    public void chargerLieu(Lieu l) {
        this.id = l.getId();
        this.nom = l.getNom();
        this.description = l.getDescription();
        this.latitude = l.getLatitude();
        this.longitude = l.getLongitude();
    }

    public void supprimerLieu(int id) {
        lieuEntrepriseBean.supprimerLieu(id);
    }
    
}
