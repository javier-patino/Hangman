package co.edu.univalle.poe.mvc.controller;

import co.edu.univalle.poe.mvc.model.BancoPalabras;
import co.edu.univalle.poe.mvc.model.Jugador;
import co.edu.univalle.poe.mvc.model.Partida;
import co.edu.univalle.poe.mvc.model.Historial;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de conectar la interfaz gráfica
 * con el modelo del juego Hangman, gestionar los eventos
 * del teclado y actualizar la información de la partida.
 *
 * @author Anderson Romero Rodríguez
 * @author Javier Patiño
 * @version 1.0
 * Fecha: 29/11/2026
 */
public class HangmanController {

    @FXML
    private VBox rootPane;
    @FXML
    private TextField txtNombre;
    @FXML
    private HBox hboxCasillas;
    @FXML
    private Label lblIntentos;
    @FXML
    private Label lblMensaje;

    private List<Label> casillasLabels = new ArrayList<>();
    private final BancoPalabras bancoPalabras = new BancoPalabras();
    private final Historial historial = new Historial();
    private Partida partida;

    @FXML
    public void iniciarNuevaPartida() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty() || nombre.contains(",")) {
            lblMensaje.setText("Error: El nombre no puede estar vacío ni tener comas.");
            return;
        }

        try {
            String palabra = bancoPalabras.seleccionarPalabra();
            Jugador jugador = new Jugador(nombre);
            partida = new Partida(jugador, palabra);
            dibujarCasillas(palabra.length());
            actualizarVista();
            lblMensaje.setText(
                    "¡Partida iniciada para " + nombre + "! Pulsa una letra."
            );

            txtNombre.setDisable(true);
            rootPane.requestFocus();

        } catch (IOException e) {
            lblMensaje.setText(
                    "Error al leer palabras.txt: " + e.getMessage()
            );
        }
    }

        // Crea las casillas de acuerdo con la longitud de la palabra
        private void dibujarCasillas(int longitud) {
            hboxCasillas.getChildren().clear();
            casillasLabels.clear();

            for (int i = 0; i < longitud; i++) {
                Label casilla = new Label("");

                casilla.setPrefSize(38, 38);
                casilla.setAlignment(Pos.CENTER);
                casilla.setStyle(
                        "-fx-border-color: #333333;"
                                + "-fx-border-width: 1.5;"
                                + "-fx-background-color: white;"
                                + "-fx-font-weight: bold;"
                                + "-fx-font-size: 16;"
                );

                casillasLabels.add(casilla);
                hboxCasillas.getChildren().add(casilla);
            }
        }

        // Procesa los eventos del teclado durante la partida
        @FXML
        public void procesarTecla(KeyEvent event) {

            if (partida == null || !partida.isPartidaEnCurso()) {
                return;
            }

            String caracter = event.getCharacter();

            if (caracter.length() != 1) {

                lblMensaje.setText("Debes ingresar una letra válida.");
                return;
            }

            String mensaje = partida.procesarLetra(caracter.charAt(0));

            lblMensaje.setText(mensaje);

            actualizarVista();

            if (!partida.isPartidaEnCurso()) {
                finalizarPartida();
            }

            event.consume();
        }

        // Actualiza las letras descubiertas y los intentos.
        private void actualizarVista() {

            String palabra = partida.getPalabraDescubierta();

            if (!partida.isPartidaEnCurso()) {
                palabra = partida.getPalabraSecreta();
            }

            for (int i = 0; i < palabra.length(); i++) {

                char letra = palabra.charAt(i);

                if (letra == '_') {

                    casillasLabels.get(i).setText("");

                } else {

                    casillasLabels.get(i).setText(
                            String.valueOf(letra).toUpperCase()
                    );
                }
            }

            lblIntentos.setText(
                    "Intentos restantes: "
                            + partida.getIntentosRestantes() + " de 6"
            );
        }

        // Guarda el resultado al finalizar la partida.
        private void finalizarPartida() {

            txtNombre.setDisable(false);

            try {

                historial.guardarPartida(partida);

            } catch (IOException e) {

                lblMensaje.setText(
                        partida.getResultado()
                                + ". Palabra: "
                                + partida.getPalabraSecreta()
                                + ". Error al guardar el historial."
                );
            }
        }

        // Consulta y muestra las partidas guardadas.
        @FXML
        public void verHistorial() {

            try {

                String contenido = historial.consultarHistorial();
                TextArea area = new TextArea("Jugador,Palabra,Resultado,Errores\n" +  contenido);

                area.setEditable(false);
                area.setWrapText(true);
                area.setPrefSize(400, 250);

                Alert alerta = new Alert(Alert.AlertType.INFORMATION);

                alerta.setTitle("Historial de partidas");
                alerta.setHeaderText("Resultados guardados");
                alerta.getDialogPane().setContent(area);

                alerta.showAndWait();

            } catch (IOException e) {

                lblMensaje.setText("Error al consultar el historial.");
            }

            if (partida != null && partida.isPartidaEnCurso()) {
                rootPane.requestFocus();
            }
        }
    }