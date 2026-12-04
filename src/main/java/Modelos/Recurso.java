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
public abstract class Recurso implements Prestable, Serializable {

    private static final long serialVersionUID = 1L;
    
    private String cod;
    private String autor;
    private String titulo;
    private boolean disponible;

    public Recurso(String cod, String autor, String titulo) {
        this.cod = cod;
        this.autor = autor;
        this.titulo = titulo;
        this.disponible = true;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    

    @Override
    public boolean estaDisponible() {
        return disponible;
    }

    @Override
    public boolean prestar(Persona usuario) {
        if (usuario == null || !disponible) {
            return false;
        }
        disponible = false;
        return true;
    }

    @Override
    public boolean devolver() {
        if (disponible) {
            return false;
        }
        disponible = true;
        return true;
    }

    public abstract String getTipo();

    public abstract String getDetalle();

    public abstract int getDiasPrestamo();
}
