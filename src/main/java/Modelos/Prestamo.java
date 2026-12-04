/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;

/**
 *
 * @author juanj
 */
public class Prestamo implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private String cod;
    private Persona usuario;
    private Recurso texto;
    private Date fechaInicio;
    private Date fechaDevolucion;
    private boolean activo;

    public Prestamo(String cod, Persona usuario, Recurso texto, Date fechaInicio, Date fechaDevolucion, boolean activo) {
        this.cod = cod;
        this.usuario = usuario;
        this.texto = texto;
        this.fechaInicio = fechaInicio;
        this.fechaDevolucion = fechaDevolucion;
        this.activo = activo;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public Persona getUsuario() {
        return usuario;
    }

    public void setUsuario(Persona usuario) {
        this.usuario = usuario;
    }

    public Recurso getTexto() {
        return texto;
    }

    public void setTexto(Recurso texto) {
        this.texto = texto;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    

    public Date getFechaLimite() {
        Calendar calendario = Calendar.getInstance();
        calendario.setTime(fechaInicio);
        calendario.add(Calendar.DAY_OF_YEAR, texto.getDiasPrestamo());
        return calendario.getTime();
    }

    public boolean devolver() {
        if (!activo) {
            return false;
        }
        texto.devolver();
        activo = false;
        fechaDevolucion = new Date();
        return true;
    }
}
