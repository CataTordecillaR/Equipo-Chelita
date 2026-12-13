package com.chelitas.chelitasrecord.controlador;

import com.chelitas.chelitasrecord.Repositorio.ProductoRepositorio;
import com.chelitas.chelitasrecord.modelo.*;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.sql.SQLException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import java.io.IOException;

public class RegistroProductoController {

    private ProductoRepositorio repositorio = new ProductoRepositorio();

    private Producto productoEnEdicion;

    @FXML
    private ComboBox<String> comboTipo;

    @FXML
    private ComboBox<Proveedor> comboProveedor;

    @FXML
    private TextField campoCodigo;

    @FXML
    private TextField campoTitulo;

    @FXML
    private TextField campoArtista;

    @FXML
    private TextField campoAnio;

    @FXML
    private TextField campoPrecio;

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
    private Label etiquetaMensaje;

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

        Proveedor seleccionado = comboProveedor.getValue();

        try {
            comboProveedor.getItems().setAll(
                    repositorio.obtenerProveedores()
            );

            comboProveedor.getSelectionModel().clearSelection();
            comboProveedor.setValue(null);

            if (seleccionado != null) {
                for (Proveedor proveedor : comboProveedor.getItems()) {
                    if (proveedor.getIdProveedor() ==
                            seleccionado.getIdProveedor()) {
                        comboProveedor.setValue(proveedor);
                        break;
                    }
                }
            }

        } catch (SQLException e) {
            etiquetaMensaje.setText("Error al cargar proveedores");
        }
    }

    @FXML
    private void onGuardarClick() {

        try {

            String tipo = comboTipo.getValue();

            if (tipo == null) {
                throw new IllegalArgumentException(
                        "Debe seleccionar un tipo de producto"
                );
            }

            String codigo = campoCodigo.getText().trim();
            String titulo = campoTitulo.getText().trim();
            String artista = campoArtista.getText().trim();

            int anio = Integer.parseInt(campoAnio.getText().trim());
            double precio = Double.parseDouble(campoPrecio.getText().trim());

            Proveedor proveedor = comboProveedor.getValue();

            EstadoProducto estado;

            if (productoEnEdicion == null) {
                estado = EstadoProducto.INGRESADO;
            } else {
                estado = productoEnEdicion.getEstado();
            }

            Producto producto;

            if (tipo.equals("Vinilo")) {

                int rpm = Integer.parseInt(campoRpm.getText().trim());
                int pulgadas = Integer.parseInt(campoPulgadas.getText().trim());

                producto = new Vinilo(
                        codigo, titulo, artista, anio,
                        precio, estado, proveedor,
                        rpm, pulgadas
                );

            } else if (tipo.equals("CD")) {

                int cantidadDiscos = Integer.parseInt(
                        campoCantidadDiscos.getText().trim()
                );

                String edicion = campoEdicion.getText().trim();

                producto = new CD(
                        codigo, titulo, artista, anio,
                        precio, estado, proveedor,
                        cantidadDiscos, edicion
                );

            } else if (tipo.equals("Casete")) {

                String tipoCinta = campoTipoCinta.getText().trim();

                int duracion = Integer.parseInt(
                        campoDuracion.getText().trim()
                );

                producto = new Casete(
                        codigo, titulo, artista, anio,
                        precio, estado, proveedor,
                        tipoCinta, duracion
                );

            } else {
                throw new IllegalArgumentException(
                        "Tipo de producto desconocido"
                );
            }

            if (productoEnEdicion == null) {
                repositorio.guardar(producto);
            } else {
                repositorio.modificar(producto);
            }

            Stage ventana = (Stage) comboTipo.getScene().getWindow();
            ventana.close();

        } catch (NumberFormatException e) {

            etiquetaMensaje.setStyle("-fx-text-fill: red;");
            etiquetaMensaje.setText("Debe ingresar valores numericos validos");

        } catch (IllegalArgumentException e) {

            etiquetaMensaje.setStyle("-fx-text-fill: red;");
            etiquetaMensaje.setText(e.getMessage());

        } catch (SQLException e) {

            etiquetaMensaje.setStyle("-fx-text-fill: red;");
            etiquetaMensaje.setText("Error al guardar el producto");
            e.printStackTrace();
        }
    }

    @FXML
    private void onCancelarClick() {
        Stage ventana = (Stage) comboTipo.getScene().getWindow();
        ventana.close();
    }

    @FXML
    private void onNuevoProveedorClick() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/chelitas/chelitasrecord/registro_proveedor_vista.fxml"
                    )
            );

            Parent root = loader.load();

            Stage ventana = new Stage();

            ventana.setTitle("Registro de proveedores");
            ventana.setScene(new Scene(root));

            ventana.initOwner(comboProveedor.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);

            ventana.setResizable(false);

            ventana.showAndWait();

            cargarProveedores();

        } catch (IOException e) {

            etiquetaMensaje.setStyle("-fx-text-fill: red;");
            etiquetaMensaje.setText("Error al abrir el registro de proveedor");

            e.printStackTrace();
        }
    }

    public void cargarProducto(Producto producto) {

        productoEnEdicion = producto;

        campoCodigo.setText(producto.getCodigo());
        campoTitulo.setText(producto.getTitulo());
        campoArtista.setText(producto.getArtista());

        campoAnio.setText(
                String.valueOf(producto.getAnioLanzamiento())
        );

        campoPrecio.setText(
                String.valueOf(producto.getPrecioBase())
        );

        for (Proveedor proveedor : comboProveedor.getItems()) {

            if (proveedor.getIdProveedor() ==
                    producto.getProveedor().getIdProveedor()) {

                comboProveedor.setValue(proveedor);
                break;
            }
        }

        if (producto instanceof Vinilo vinilo) {

            comboTipo.setValue("Vinilo");

            campoRpm.setText(String.valueOf(vinilo.getRpm()));

            campoPulgadas.setText(
                    String.valueOf(vinilo.getPulgadas())
            );

        } else if (producto instanceof CD cd) {

            comboTipo.setValue("CD");

            campoCantidadDiscos.setText(
                    String.valueOf(cd.getCantidadDiscos())
            );

            campoEdicion.setText(cd.getEdicion());

        } else if (producto instanceof Casete casete) {

            comboTipo.setValue("Casete");

            campoTipoCinta.setText(casete.getTipoCinta());

            campoDuracion.setText(
                    String.valueOf(casete.getDuracionMin())
            );
        }

        habilitarCampos();

        campoCodigo.setDisable(true);
        comboTipo.setDisable(true);
    }

}