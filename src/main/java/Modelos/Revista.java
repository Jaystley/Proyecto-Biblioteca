/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

/**
 *
 * @author juanj
 */
public class Revista extends Recurso {
    private String volumen;

    public Revista(String volumen, String cod, String autor, String titulo) {
        super(cod, autor, titulo);
        this.volumen = volumen;
    }

    public String getVolumen() {
        return volumen;
    }

    public void setVolumen(String volumen) {
        this.volumen = volumen;
    }

    public String getCod() {
        return super.getCod();
    }

    public void setCod(String cod) {
        super.setCod(cod);
    }

    public String getAutor() {
        return super.getAutor();
    }

    public void setAutor(String autor) {
        super.setAutor(autor);
    }

    public String getTitulo() {
        return super.getTitulo();
    }

    public void setTitulo(String titulo) {
        super.setTitulo(titulo);
    }

    public boolean isDisponible() {
        return super.isDisponible();
    }

    public void setDisponible(boolean disponible) {
        super.setDisponible(disponible);
    }
    
    

    @Override
    public String getTipo() {
        return "Revista";
    }

    @Override
    public String getDetalle() {
        return "Volumen: " + volumen;
    }

    @Override
    public int getDiasPrestamo() {
        return 7;
    }
}
