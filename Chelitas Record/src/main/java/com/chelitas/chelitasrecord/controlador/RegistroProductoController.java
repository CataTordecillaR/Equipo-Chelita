package com.chelitas.chelitasrecord.controlador;

import com.chelitas.chelitasrecord.Repositorio.ProductoRepositorio;
import com.chelitas.chelitasrecord.modelo.Proveedor;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.sql.SQLException;

public class RegistroProductoController {

    private ProductoRepositorio repositorio = new ProductoRepositorio();

    @FXML
    private ComboBox<String> comboTipo;

    @FXML
    private ComboBox<Proveedor> comboProveedor;

    @FXML
    private Label etiquetaMensaje;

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

        cargarProveedores();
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

    private void cargarProveedores() {

        try {
            comboProveedor.getItems().setAll(
                    repositorio.obtenerProveedores()
            );

        } catch (SQLException e) {
            etiquetaMensaje.setText("Error al cargar proveedores");
        }
    }
}