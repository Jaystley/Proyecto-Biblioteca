/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

/**
 *
 * @author juanj
 */
public class Bibliotecario extends Persona {
    
    private String carnet;

    public Bibliotecario(String id, String nom, String correo, String tel, String carnet) {
        super(id, nom, correo, tel);
        this.carnet = carnet;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getId() {
        return super.getId();
    }

    public void setId(String id) {
        super.setId(id);
    }

    public String getNom() {
        return super.getNom();
    }

    public void setNom(String nom) {
        super.setNom(nom);
    }

    public String getCorreo() {
        return super.getCorreo();
    }

    public void setCorreo(String correo) {
        super.setCorreo(correo);
    }

    public String getTel() {
        return super.getTel();
    }

    public void setTel(String tel) {
        super.setTel(tel);
    }
    
    

    @Override
    public String getRol() {
        return "Bibliotecario";
    }

    @Override
    public int getMaxPrestamos() {
        return 5;
    }

    @Override
    public String getDetalle() {
        return "Carnet: " + carnet;
    }
}
