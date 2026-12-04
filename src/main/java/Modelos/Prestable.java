package Modelos;

public interface Prestable {

    boolean prestar(Persona usuario);

    boolean devolver();

    boolean estaDisponible();
}
