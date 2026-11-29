package co.edu.univalle.poe.mvc.model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.charset.StandardCharsets;

/**
 * Clase encargada de guardar y consultar el historial
 * de las partidas finalizadas del juego Hangman.
 *
 * @author Anderson Romero Rodríguez
 * @author Javier Patiño
 * @version 1.0
 * Fecha: 29/11/2026
 */
public class Historial {

    private final String ruta = "historial.txt";

    // Guarda el resultado de una partida finalizada.
    public void guardarPartida(Partida partida) throws IOException {

        if (partida.isPartidaEnCurso()) {
            return;
        }

        String registro = partida.getJugador().getNombre() + ","
                + partida.getPalabraSecreta() + ","
                + partida.getResultado() + ","
                + partida.getErrores()
                + System.lineSeparator();

        Files.write(
                Paths.get(ruta),
                registro.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    // Lee y devuelve el historial de partidas.
    public String consultarHistorial() throws IOException {

        if (Files.notExists(Paths.get(ruta))) {
            return "No hay partidas guardadas.";
        }

        String contenido = new String(
                Files.readAllBytes(Paths.get(ruta)),
                StandardCharsets.UTF_8
        );

        if (contenido.trim().isEmpty()) {
            return "No hay partidas guardadas.";
        }

        return contenido;
    }
}
