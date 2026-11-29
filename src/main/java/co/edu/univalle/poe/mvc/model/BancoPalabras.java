package co.edu.univalle.poe.mvc.model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

/**
 * Clase encargada de leer las palabras desde un archivo
 * de texto y seleccionar una palabra secreta al azar.
 *
 * @author Anderson  Romero Rodríguez
 * @author Javier Patiño
 * @version 1.0
 * Fecha: 28/11/2026
 */
public class BancoPalabras {

    private final String ruta = "palabras.txt";
    private final Random random = new Random();

    //Aqui se ee el archivo y selecciona una palabra aleatoria.//
    public String seleccionarPalabra() throws IOException {

        List<String> palabras = Files.readAllLines(Paths.get(ruta));

        palabras.removeIf(palabra -> palabra.trim().isEmpty());

        if (palabras.isEmpty()) {
            throw new IOException("El archivo de palabras está vacío.");
        }

        int posicion = random.nextInt(palabras.size());

        return palabras.get(posicion).trim();
    }
}