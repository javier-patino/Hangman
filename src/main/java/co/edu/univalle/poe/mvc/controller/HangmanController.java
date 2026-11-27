package co.edu.univalle.poe.mvc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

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

    @FXML
    public void iniciarNuevaPartida() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty() || nombre.contains(",")) {
            lblMensaje.setText("Error: El nombre no puede estar vacío ni tener comas.");
            return;
        }

        // Prueba visual temporal con 7 casillas ("palabra")
        dibujarCasillas(7);
        lblIntentos.setText("Intentos restantes: 6 de 6");
        lblMensaje.setText("¡Partida iniciada para " + nombre + "! Pulsa una letra.");

        // Quita el foco del TextField para que el VBox capture el teclado
        rootPane.requestFocus();
    }

    private void dibujarCasillas(int longitud) {
        hboxCasillas.getChildren().clear();
        casillasLabels.clear();

        for (int i = 0; i < longitud; i++) {
            Label casilla = new Label("");
            casilla.setPrefSize(38, 38);
            casilla.setAlignment(Pos.CENTER);
            casilla.setStyle("-fx-border-color: #333333; -fx-border-width: 1.5; -fx-background-color: white; -fx-font-weight: bold; -fx-font-size: 16;");

            casillasLabels.add(casilla);
            hboxCasillas.getChildren().add(casilla);
        }
    }

    @FXML
    public void procesarTecla(KeyEvent event) {
        String caracter = event.getCharacter();
        lblMensaje.setText("Tecla detectada: " + caracter.toUpperCase());
    }

    @FXML
    public void verHistorial() {
        lblMensaje.setText("Aquí se mostrará el historial de partidas.");
    }
}