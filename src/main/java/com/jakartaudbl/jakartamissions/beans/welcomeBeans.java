/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jakartaudbl.jakartamissions.beans;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.text.DecimalFormat;
/**
 *
 * @author User
 */
@RequestScoped
@Named

public class welcomeBeans {
    private String nom;
    private String message;
    private String msgDeviseUsd;  // Résultat conversion IDR → USD
    private String msgDeviseIdr;  // Résultat conversion USD → IDR
    private float usd;
    private float idr;
    private final DecimalFormat df = new DecimalFormat("#,###.##");
    public float getUsd() { return usd; }
    public void setUsd(float usd) { this.usd = usd; }
    public float getIdr() { return idr; }
    public void setIdr(float idr) { this.idr = idr; }
    public String getMsgDeviseUsd() { return msgDeviseUsd; }
    public String getMsgDeviseIdr() { return msgDeviseIdr; }
    public void usdToIdr() {
        this.idr = this.usd * 15500.0f;
        this.msgDeviseIdr = df.format(this.idr);
    }
    public void idrToUsd(){
        this.usd = this.idr / 15500.0f;
        this.msgDeviseUsd = df.format(this.usd);
    }
    public String getNom(){ return nom; }
    public void setNom(String nom){ this.nom = nom; }
    public String getMessage(){ return message; }
    public void setMessage(String message){ this.message = message; }
    public void afficher(){ this.message = "Welcome to Indonesia dear " + this.nom;}
}