package com.chelitas.chelitasrecord.dao;

import com.chelitas.chelitasrecord.modelo.Usuario;

import java.sql.SQLException;

public interface UsuarioDAO {

    Usuario buscarPorCredenciales(String nombreUsuario, String contrasena) throws SQLException;

}
