package com.chelitas.chelitasrecord.controlador;

import com.chelitas.chelitasrecord.Repositorio.UsuarioRepositorio;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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

        try{repositorio.iniciarSesion(usuario, contrasena);
        etiquetaError.setText("Inicio de sesion correcto");
        }catch (IllegalArgumentException e){
            etiquetaError.setText(e.getMessage());
        }catch (SQLException e){
            etiquetaError.setText("Error de base de datos : " + e.getMessage());
        }
    }

}
