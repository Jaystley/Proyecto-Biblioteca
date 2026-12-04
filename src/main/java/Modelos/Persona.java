/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import java.io.Serializable;

/**
 *
 * @author juanj
 */
public class Persona implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nom;
    private String correo;
    private String tel;

    public Persona(String id, String nom, String correo, String tel) {
        this.id = id;
        this.nom = nom;
        this.correo = correo;
        this.tel = tel;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }
    
    

    public String getRol() {
        return "Usuario";
    }

    public int getMaxPrestamos() {
        return 3;
    }

    public String getDetalle() {
        return "-";
    }
}
