package co.edu.univalle.poe.mvc.model;

/**
 * Clase encargada de almacenar y proporcionar
 * el nombre del jugador en el juego Hangman.
 *
 * @author Anderson Romero Rodríguez
 * @author Javier Patiño
 * @version 1.0
 * Fecha: 28/11/2026
 */

public class Jugador {

    private final String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}