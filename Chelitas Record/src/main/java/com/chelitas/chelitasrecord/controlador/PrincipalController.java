package com.chelitas.chelitasrecord.controlador;

import com.chelitas.chelitasrecord.Repositorio.ProductoRepositorio;
import com.chelitas.chelitasrecord.modelo.Producto;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import com.chelitas.chelitasrecord.modelo.EstadoProducto;

import java.sql.SQLException;

public class PrincipalController {

    @FXML
    private TextField campoBuscar;

    @FXML
    private TableView<Producto> tablaProductos;

    @FXML
    private TableColumn<Producto, String> colCodigo;

    @FXML
    private TableColumn<Producto, String> colTitulo;

    @FXML
    private TableColumn<Producto, String> colTipo;

    @FXML
    private TableColumn<Producto, String> colProveedor;

    @FXML
    private TableColumn<Producto, String> colEstado;

    @FXML
    private TableColumn<Producto, String> colValor;

    @FXML
    private Label etiquetaMensaje;

    private ProductoRepositorio repositorio = new ProductoRepositorio();

    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCodigo()));
        colTitulo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getTitulo()));
        colTipo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getClass().getSimpleName()));
        colProveedor.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getProveedor().getNombre()));
        colEstado.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getEstado().name()));
        colValor.setCellValueFactory(dato -> new SimpleStringProperty(String.valueOf(dato.getValue().calcularPrecioFinal())));

        tablaProductos.setItems(listaProductos);
        cargarProductos();

        campoBuscar.textProperty().addListener((observable, valorAnterior, valorNuevo) -> {
            buscarProductos(valorNuevo);
        });

    }

    private void cargarProductos() {
        try {
            listaProductos.setAll(repositorio.obtenerTodos());
            etiquetaMensaje.setText("");
        } catch (SQLException e) {
            etiquetaMensaje.setText("Error de base de datos: " + e.getMessage());
        }
    }

    private void buscarProductos(String texto) {
        try {
            if (texto == null || texto.trim().isEmpty()) {
                cargarProductos();
            } else {
                listaProductos.setAll(repositorio.buscar(texto.trim()));
                etiquetaMensaje.setText("");
            }
        } catch (SQLException e) {
            etiquetaMensaje.setText("Error al buscar: " + e.getMessage());
        }
    }

    @FXML
    void onAgregarClick() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/chelitas/chelitasrecord/registro_producto_vista.fxml"
                    )
            );

            Stage ventana = new Stage();
            ventana.setTitle("Registrar producto");
            ventana.setScene(new Scene(loader.load()));

            ventana.setOnHidden(evento -> {
                buscarProductos(campoBuscar.getText());
            });

            ventana.show();

        } catch (IOException e) {
            etiquetaMensaje.setText("Error al abrir el formulario");
            e.printStackTrace();
        }
    }

    @FXML
    void onEditarClick() {

        Producto seleccionado = tablaProductos
                .getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            etiquetaMensaje.setText("Debe seleccionar un producto");
            return;
        }

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/chelitas/chelitasrecord/registro_producto_vista.fxml"
                    )
            );

            Scene escena = new Scene(loader.load());

            RegistroProductoController controlador = loader.getController();

            controlador.cargarProducto(seleccionado);

            Stage ventana = new Stage();
            ventana.setTitle("Editar producto");
            ventana.setScene(escena);
            ventana.showAndWait();

            cargarProductos();

        } catch (IOException e) {
            etiquetaMensaje.setText("Error al abrir el formulario");
            e.printStackTrace();
        }
    }

    @FXML
    void onEliminarClick() {

        Producto seleccionado = tablaProductos
                .getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            etiquetaMensaje.setText("Debe seleccionar un producto");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar producto");
        confirmacion.setHeaderText("Confirmar eliminación");

        confirmacion.setContentText(
                "¿Está seguro de eliminar el producto "
                        + seleccionado.getCodigo() + "?"
        );

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            try {

                repositorio.eliminar(seleccionado.getCodigo());

                cargarProductos();

                etiquetaMensaje.setText("Producto eliminado correctamente");

            } catch (SQLException e) {

                etiquetaMensaje.setText("Error al eliminar el producto");

                e.printStackTrace();
            }
        }
    }

    @FXML
    void onCambiarEstadoClick() {

        Producto seleccionado = tablaProductos
                .getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            etiquetaMensaje.setText("Debe seleccionar un producto");
            return;
        }

        EstadoProducto estadoActual = seleccionado.getEstado();

        if (estadoActual == EstadoProducto.VENDIDO) {
            etiquetaMensaje.setText("El producto ya se encuentra vendido");
            return;
        }

        EstadoProducto nuevoEstado = estadoActual.siguienteEstado();

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Cambiar estado");
        confirmacion.setHeaderText("Confirmar cambio de estado");

        confirmacion.setContentText(
                "Producto: " + seleccionado.getCodigo()
                        + "\nEstado actual: " + estadoActual
                        + "\nNuevo estado: " + nuevoEstado
        );

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            try {
                repositorio.cambiarEstado(
                        seleccionado.getCodigo(), nuevoEstado);

                buscarProductos(campoBuscar.getText());

                etiquetaMensaje.setText("Estado actualizado correctamente");

            } catch (IllegalArgumentException | SQLException e) {
                etiquetaMensaje.setText(e.getMessage());
            }
        }
    }
}