package co.edu.univalle.poe.mvc.model;

import java.util.HashSet;
import java.util.Set;

/**
 * Clase encargada de controlar la lógica del juego Hangman,
 * gestionar las letras probadas, los intentos restantes
 * y determinar si el jugador gana o pierde la partida.
 *
 * @author Anderson Romero Rodríguez
 * @author Javier Patiño
 * @version 1.0
 * Fecha: 29/11/2026
 */
public class Partida {

    private final Jugador jugador;
    private final String palabraSecreta;
    private final char[] palabraDescubierta;
    private final Set<Character> letrasProbadas;

    private int errores;
    private boolean partidaEnCurso;
    private String resultado;

    // Constructor de la partida.
    public Partida(Jugador jugador, String palabraSecreta) {

        this.jugador = jugador;
        this.palabraSecreta = palabraSecreta;
        this.palabraDescubierta = new char[palabraSecreta.length()];
        this.letrasProbadas = new HashSet<>();

        errores = 0;
        partidaEnCurso = true;
        resultado = "";

        // Inicializa las casillas de la palabra.
        for (int i = 0; i < palabraDescubierta.length; i++) {
            palabraDescubierta[i] = '_';
        }
    }

    // Procesa la letra ingresada por el jugador.
    public String procesarLetra(char letra) {

        if (!partidaEnCurso) {
            return "La partida ha finalizado.";
        }

        letra = Character.toLowerCase(letra);

        // Valida que el dato ingresado sea una letra.
        if (letra < 'a' || letra > 'z') {
            return "Debes ingresar una letra válida.";
        }

        // Comprueba si la letra ya fue probada.
        if (letrasProbadas.contains(letra)) {
            return "Esta letra ya fue probada.";
        }

        letrasProbadas.add(letra);

        int coincidencias = 0;

        // Busca todas las posiciones de la letra.
        for (int i = 0; i < palabraSecreta.length(); i++) {

            if (palabraSecreta.charAt(i) == letra) {
                palabraDescubierta[i] = letra;
                coincidencias++;
            }
        }

        // Aqui se descuenta un intento si la letra es incorrecta.
        if (coincidencias == 0) {
            errores++;
        }

        verificarResultado();

        if (!partidaEnCurso) {
            return resultado + ". Palabra: " + palabraSecreta;
        }

        if (coincidencias > 0) {
            return "La letra " + letra + " aparece "
                    + coincidencias + " veces.";
        }

        return "La letra " + letra + " no está en la palabra.";
    }

    // Determina si el jugador ganó o perdió.
    private void verificarResultado() {

        if (new String(palabraDescubierta).equals(palabraSecreta)) {

            resultado = "Victoria";
            partidaEnCurso = false;

        } else if (errores == 6) {

            resultado = "Derrota";
            partidaEnCurso = false;
        }
    }

    // Métodos para consultar los datos de la partida.

    public Jugador getJugador() {
        return jugador;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public String getPalabraDescubierta() {
        return new String(palabraDescubierta);
    }

    public int getErrores() {
        return errores;
    }

    public int getIntentosRestantes() {
        return 6 - errores;
    }

    public boolean isPartidaEnCurso() {
        return partidaEnCurso;
    }

    public String getResultado() {
        return resultado;
    }
}
