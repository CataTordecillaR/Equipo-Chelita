package com.chelitas.chelitasrecord.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class RegistroProductoController {

    @FXML
    private ComboBox<String> comboTipo;

    @FXML
    private TextField campoRpm;

    @FXML
    private TextField campoPulgadas;

    @FXML
    private TextField campoCantidadDiscos;

    @FXML
    private TextField campoEdicion;

    @FXML
    private TextField campoTipoCinta;

    @FXML
    private TextField campoDuracion;

    @FXML
    public void initialize() {

        comboTipo.getItems().addAll("Vinilo", "CD", "Casete");

        comboTipo.setOnAction(evento -> habilitarCampos());
    }

    private void habilitarCampos() {

        String tipo = comboTipo.getValue();

        campoRpm.setDisable(!"Vinilo".equals(tipo));
        campoPulgadas.setDisable(!"Vinilo".equals(tipo));

        campoCantidadDiscos.setDisable(!"CD".equals(tipo));
        campoEdicion.setDisable(!"CD".equals(tipo));

        campoTipoCinta.setDisable(!"Casete".equals(tipo));
        campoDuracion.setDisable(!"Casete".equals(tipo));
    }
}