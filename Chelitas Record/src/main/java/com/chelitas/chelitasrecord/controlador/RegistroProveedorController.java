package com.chelitas.chelitasrecord.controlador;

import com.chelitas.chelitasrecord.Repositorio.ProductoRepositorio;
import com.chelitas.chelitasrecord.modelo.Proveedor;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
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
    private ComboBox<Proveedor> comboEliminarProveedor;

    @FXML
    private void initialize() {
        cargarProveedores();
    }

    private void cargarProveedores() {

        try {
            comboEliminarProveedor.getItems().setAll(
                    repositorio.obtenerProveedores()
            );

        } catch (SQLException e) {
            etiquetaMensaje.setStyle("-fx-text-fill: red;");
            etiquetaMensaje.setText("Error al cargar los proveedores");
        }
    }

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
    private void onEliminarProveedorClick() {

        Proveedor proveedor = comboEliminarProveedor.getValue();

        if (proveedor == null) {
            etiquetaMensaje.setStyle("-fx-text-fill: red;");
            etiquetaMensaje.setText("Seleccione un proveedor");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);

        alerta.setTitle("Eliminar proveedor");
        alerta.setHeaderText("Confirmar eliminación");
        alerta.setContentText(
                "¿Desea eliminar a " + proveedor.getNombre() + "?"
        );

        if (alerta.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        try {

            repositorio.eliminarProveedor(proveedor.getIdProveedor());

            cargarProveedores();
            comboEliminarProveedor.getSelectionModel().clearSelection();
            comboEliminarProveedor.setValue(null);

            etiquetaMensaje.setStyle("-fx-text-fill: green;");
            etiquetaMensaje.setText("Proveedor eliminado correctamente");

        } catch (SQLException e) {
            etiquetaMensaje.setStyle("-fx-text-fill: red;");

            if (e.getErrorCode() == 1451) {
                etiquetaMensaje.setText("El proveedor tiene productos asociados");
            } else {
                etiquetaMensaje.setText("Error al eliminar el proveedor");
            }
        }
    }

    @FXML
    private void onCancelarClick() {

        Stage ventana = (Stage) campoNombre.getScene().getWindow();
        ventana.close();
    }
}