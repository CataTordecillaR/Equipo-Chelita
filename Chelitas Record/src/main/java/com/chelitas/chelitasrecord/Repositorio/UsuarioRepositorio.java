package com.chelitas.chelitasrecord.Repositorio;

import com.chelitas.chelitasrecord.dao.UsuarioDAO;
import com.chelitas.chelitasrecord.dao.UsuarioDAOimplementacion;
import com.chelitas.chelitasrecord.modelo.Usuario;

import java.sql.SQLException;

public class UsuarioRepositorio {

    private UsuarioDAO dao = new UsuarioDAOimplementacion();

    public Usuario iniciarSesion(String nombreUsuario, String contrasena) throws SQLException {
        Usuario usuario = dao.buscarPorCredenciales(nombreUsuario, contrasena);

        if (usuario == null) {
            throw new IllegalArgumentException("Usuario o contraseña incorrectos");
        }
        return usuario;
    }
}
