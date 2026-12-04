package Persistencia;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Clase generica sencilla para guardar y recuperar objetos serializados en un archivo.
 * Basada en la clase Archivo<A> del material "Manejo de Archivos en Java".
 */
public class Archivo<A> {

    private File fila;

    public Archivo(File fila) {
        this.fila = fila;
    }

    public boolean salvar(A objeto) {
        try {
            if (!fila.exists()) {
                fila.createNewFile();
            }
            try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fila))) {
                output.writeObject(objeto);
            }
            return true;
        } catch (IOException ex) {
            System.err.println("Error al guardar el archivo: " + ex.getMessage());
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public A recuperar() {
        if (!fila.exists() || fila.length() == 0) {
            return null;
        }
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(fila))) {
            return (A) input.readObject();
        } catch (EOFException eof) {
            return null;
        } catch (IOException | ClassNotFoundException ex) {
            System.err.println("Error al leer el archivo: " + ex.getMessage());
            return null;
        }
    }
}
