package com.chelitas.chelitasrecord.controlador;

import com.chelitas.chelitasrecord.Repositorio.UsuarioRepositorio;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    @FXML
    private PasswordField campoContrasena;

    @FXML
    private TextField campoUsuario;

    @FXML
    private Label etiquetaError;

    private UsuarioRepositorio repositorio = new UsuarioRepositorio();

    @FXML
    void onIngresarClick() {

        String usuario = campoUsuario.getText().trim();
        String contrasena = campoContrasena.getText().trim();

        if (usuario.isEmpty() || contrasena.isEmpty()){
            etiquetaError.setText("Error con los datos ingresados..");
            return;
        }

        try{
            repositorio.iniciarSesion(usuario, contrasena);
            abrirPrincipal();
        }catch (IllegalArgumentException e){
            etiquetaError.setText(e.getMessage());
        }catch (SQLException e){
            etiquetaError.setText("Error de base de datos : " + e.getMessage());
        }catch (IOException e){
            etiquetaError.setText("No se pudo abrir la ventana principal");
        }
    }
    private void abrirPrincipal() throws IOException {
        FXMLLoader cargador = new FXMLLoader(
                getClass().getResource("/com/chelitas/chelitasrecord/principal_vista.fxml"));
        Scene escena = new Scene(cargador.load());

        Stage ventana = (Stage) campoUsuario.getScene().getWindow();
        ventana.setTitle("Chelitas Record - Inventario");
        ventana.setScene(escena);

    }
}