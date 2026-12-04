/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

/**
 *
 * @author juanj
 */

public class ListaDinamica<T> implements Iterable<T>, Serializable {

    private static final long serialVersionUID = 1L;

    private Nodo<T> raiz;
    private Nodo<T> ultimo;
    private int tamanio;

    public ListaDinamica() {
        raiz = null;
        ultimo = null;
        tamanio = 0;
    }

    public boolean estaVacia() {
        return raiz == null;
    }

    // Cantidad de elementos
    public int tamanio() {
        return tamanio;
    }

    // Agregar al inicio
    public void agregarInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.setSig(raiz);
        raiz = nuevo;
        if (ultimo == null) {
            ultimo = nuevo;
        }
        tamanio++;
    }

    // Agregar al final
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (raiz == null) {
            raiz = nuevo;
        } else {
            ultimo.setSig(nuevo);
        }
        ultimo = nuevo;
        tamanio++;
    }

    // Insertar en una posición (0 = inicio, tamanio() = final)
    public void insertar(int pos, T dato) {
        if (pos < 0 || pos > tamanio) {
            throw new IndexOutOfBoundsException("Posición inválida: " + pos);
        }
        if (pos == 0) {
            agregarInicio(dato);
            return;
        }
        if (pos == tamanio) {
            agregar(dato);
            return;
        }
        Nodo<T> anterior = nodoEn(pos - 1);
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.setSig(anterior.getSig());
        anterior.setSig(nuevo);
        tamanio++;
    }

    // Obtener el dato de una posición
    public T obtener(int pos) {
        if (pos < 0 || pos >= tamanio) {
            throw new IndexOutOfBoundsException("Posición inválida: " + pos);
        }
        return nodoEn(pos).getDato();
    }

    // Eliminar por posición (devuelve el dato eliminado)
    public T eliminar(int pos) {
        if (pos < 0 || pos >= tamanio) {
            throw new IndexOutOfBoundsException("Posición inválida: " + pos);
        }
        T eliminado;
        if (pos == 0) {
            eliminado = raiz.getDato();
            raiz = raiz.getSig();
            if (raiz == null) {
                ultimo = null;
            }
        } else {
            Nodo<T> anterior = nodoEn(pos - 1);
            Nodo<T> objetivo = anterior.getSig();
            eliminado = objetivo.getDato();
            anterior.setSig(objetivo.getSig());
            if (objetivo == ultimo) {
                ultimo = anterior;
            }
        }
        tamanio--;
        return eliminado;
    }

    // Eliminar el primer elemento igual al dato recibido
    public boolean eliminarDato(T dato) {
        int pos = buscar(dato);
        if (pos < 0) {
            return false;
        }
        eliminar(pos);
        return true;
    }

    // Buscar: devuelve la posición o -1 si no está
    public int buscar(T dato) {
        int pos = 0;
        Nodo<T> actual = raiz;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return pos;
            }
            actual = actual.getSig();
            pos++;
        }
        return -1;
    }

    // Primer elemento que cumple la condición, o null
    public T buscarPor(Predicate<T> condicion) {
        Nodo<T> actual = raiz;
        while (actual != null) {
            if (condicion.test(actual.getDato())) {
                return actual.getDato();
            }
            actual = actual.getSig();
        }
        return null;
    }

    // Nueva lista con los elementos que cumplen la condición
    public ListaDinamica<T> filtrar(Predicate<T> condicion) {
        ListaDinamica<T> resultado = new ListaDinamica<>();
        Nodo<T> actual = raiz;
        while (actual != null) {
            if (condicion.test(actual.getDato())) {
                resultado.agregar(actual.getDato());
            }
            actual = actual.getSig();
        }
        return resultado;
    }

    private Nodo<T> nodoEn(int pos) {
        Nodo<T> actual = raiz;
        for (int i = 0; i < pos; i++) {
            actual = actual.getSig();
        }
        return actual;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = raiz;

            @Override
            public boolean hasNext() {
                return actual != null;
            }

            @Override
            public T next() {
                if (actual == null) {
                    throw new NoSuchElementException();
                }
                T dato = actual.getDato();
                actual = actual.getSig();
                return dato;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Nodo<T> actual = raiz;
        while (actual != null) {
            sb.append(actual.getDato());
            if (actual.getSig() != null) sb.append(", ");
            actual = actual.getSig();
        }
        return sb.append("]").toString();
    }
}
