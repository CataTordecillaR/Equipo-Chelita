package com.chelitas.chelitasrecord.controlador;

import com.chelitas.chelitasrecord.Repositorio.ProductoRepositorio;
import com.chelitas.chelitasrecord.modelo.Proveedor;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.sql.SQLException;

public class RegistroProveedorController {

    private ProductoRepositorio repositorio = new ProductoRepositorio();

    @FXML
    private TextField campoNombre;

    @FXML
    private TextField campoPais;

    @FXML
    private TextField campoTelefono;

    @FXML
    private Label etiquetaMensaje;

    @FXML
    private void onGuardarClick() {

        try {

            String nombre = campoNombre.getText().trim();
            String pais = campoPais.getText().trim();
            String telefono = campoTelefono.getText().trim();

            Proveedor proveedor = new Proveedor(
                    0, telefono, pais, nombre
            );

            repositorio.guardarProveedor(proveedor);

            Stage ventana = (Stage) campoNombre.getScene().getWindow();
            ventana.close();

        } catch (IllegalArgumentException e) {

            etiquetaMensaje.setStyle("-fx-text-fill: red;");
            etiquetaMensaje.setText(e.getMessage());

        } catch (SQLException e) {

            etiquetaMensaje.setStyle("-fx-text-fill: red;");
            etiquetaMensaje.setText("Error al guardar el proveedor");
            e.printStackTrace();
        }
    }

    @FXML
    private void onCancelarClick() {

        Stage ventana = (Stage) campoNombre.getScene().getWindow();
        ventana.close();
    }
}