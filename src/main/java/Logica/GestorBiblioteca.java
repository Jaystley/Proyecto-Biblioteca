package Logica;

import Modelos.Bibliotecario;
import Modelos.Libro;
import Modelos.ListaDinamica;
import Modelos.Persona;
import Modelos.Prestamo;
import Modelos.Recurso;
import Modelos.Revista;
import Persistencia.Archivo;
import java.io.File;
import java.io.Serializable;
import java.util.Date;

public class GestorBiblioteca implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int TIPO_LIBRO = 0;
    public static final int TIPO_REVISTA = 1;

    public static final int CRITERIO_CODIGO = 0;
    public static final int CRITERIO_TITULO = 1;
    public static final int CRITERIO_AUTOR = 2;

    private final ListaDinamica<Persona> usuarios = new ListaDinamica<>();
    private final ListaDinamica<Recurso> recursos = new ListaDinamica<>();
    private final ListaDinamica<Prestamo> prestamos = new ListaDinamica<>();
    private int contadorPrestamos = 1000;

    public Persona registrarUsuario(String id, String nom, String correo, String tel,
                                    boolean esBibliotecario, String carnet) {
        exigir(id);
        exigir(nom);
        exigir(correo);
        exigir(tel);
        if (esBibliotecario) {
            exigir(carnet);
        }

        if (buscarUsuario(id) != null) {
            throw new IllegalArgumentException("Ya existe un usuario con esta id");
        }

        Persona nuevo;
        if (esBibliotecario) {
            nuevo = new Bibliotecario(id.trim(), nom.trim(), correo.trim(), tel.trim(), carnet.trim());
        } else {
            nuevo = new Persona(id.trim(), nom.trim(), correo.trim(), tel.trim());
        }
        usuarios.agregar(nuevo);
        return nuevo;
    }

    public Persona buscarUsuario(String id) {
        String buscado = id == null ? "" : id.trim();
        return usuarios.buscarPor(u -> u.getId().equals(buscado));
    }

    public Recurso registrarRecurso(int tipo, String cod, String autor, String titulo, String detalle) {
        exigir(cod);
        exigir(autor);
        exigir(titulo);
        exigir(detalle);

        if (buscarRecurso(cod) != null) {
            throw new IllegalArgumentException("Ya existe un recurso con este cod");
        }

        Recurso nuevo;
        if (tipo == TIPO_REVISTA) {
            nuevo = new Revista(detalle.trim(), cod.trim(), autor.trim(), titulo.trim());
        } else {
            nuevo = new Libro(detalle.trim(), cod.trim(), autor.trim(), titulo.trim());
        }
        recursos.agregar(nuevo);
        return nuevo;
    }

    public Recurso buscarRecurso(String cod) {
        String buscado = cod == null ? "" : cod.trim();
        return recursos.buscarPor(r -> r.getCod().equals(buscado));
    }

    public ListaDinamica<Recurso> buscarRecursos(int criterio, String texto) {
        String buscado = texto == null ? "" : texto.trim().toLowerCase();
        return recursos.filtrar(r -> {
            String campo;
            if (criterio == CRITERIO_CODIGO) {
                campo = r.getCod();
            } else if (criterio == CRITERIO_TITULO) {
                campo = r.getTitulo();
            } else {
                campo = r.getAutor();
            }
            return campo.toLowerCase().contains(buscado);
        });
    }

    public Prestamo realizarPrestamo(String idUsuario, String codRecurso) {
        exigir(idUsuario);
        exigir(codRecurso);

        Persona usuario = buscarUsuario(idUsuario);
        Recurso recurso = buscarRecurso(codRecurso);

        if (usuario == null || recurso == null) {
            throw new IllegalArgumentException("No se encontraron recursos y/o usuarios que coincidan");
        }
        if (prestamosActivos(usuario.getId()).tamanio() >= usuario.getMaxPrestamos()) {
            throw new IllegalArgumentException("El usuario ya tiene el máximo de " + usuario.getMaxPrestamos() + " préstamos activos");
        }
        if (!recurso.prestar(usuario)) {
            throw new IllegalArgumentException("El recurso no está disponible");
        }

        contadorPrestamos++;
        Prestamo prestamo = new Prestamo(String.valueOf(contadorPrestamos), usuario, recurso, new Date(), null, true);
        prestamos.agregar(prestamo);
        return prestamo;
    }

    public Prestamo buscarPrestamo(String codPrestamo) {
        String buscado = codPrestamo == null ? "" : codPrestamo.trim();
        return prestamos.buscarPor(p -> p.getCod().equals(buscado));
    }

    public Prestamo registrarDevolucion(String codPrestamo) {
        exigir(codPrestamo);

        Prestamo prestamo = buscarPrestamo(codPrestamo);
        if (prestamo == null) {
            throw new IllegalArgumentException("No existe un préstamo con ese código");
        }
        if (!prestamo.devolver()) {
            throw new IllegalArgumentException("Este préstamo ya fue devuelto");
        }
        return prestamo;
    }

    public ListaDinamica<Prestamo> prestamosActivos(String idUsuario) {
        exigir(idUsuario);
        String id = idUsuario.trim();
        if (buscarUsuario(id) == null) {
            throw new IllegalArgumentException("No existe un usuario con esa identificación");
        }
        return prestamos.filtrar(p -> p.isActivo() && p.getUsuario().getId().equals(id));
    }

    public ListaDinamica<Persona> getUsuarios() {
        return usuarios;
    }

    public ListaDinamica<Recurso> getRecursos() {
        return recursos;
    }

    public ListaDinamica<Prestamo> getPrestamos() {
        return prestamos;
    }

    public boolean guardar(File file) {
        Archivo<GestorBiblioteca> archivo = new Archivo<>(file);
        return archivo.salvar(this);
    }

    public static GestorBiblioteca cargar(File file) {
        Archivo<GestorBiblioteca> archivo = new Archivo<>(file);
        GestorBiblioteca cargado = archivo.recuperar();
        if (cargado == null) {
            return new GestorBiblioteca();
        }
        return cargado;
    }

    private void exigir(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("Por favor, complete todos los campos");
        }
    }
}
