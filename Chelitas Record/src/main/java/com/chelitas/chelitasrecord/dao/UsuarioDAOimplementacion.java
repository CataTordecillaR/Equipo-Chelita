package com.chelitas.chelitasrecord.dao;

import com.chelitas.chelitasrecord.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAOimplementacion implements UsuarioDAO {

    @Override
    public Usuario buscarPorCredenciales(String nombreUsuario, String contrasena) throws SQLException {
      String sql = "SELECT * FROM usuario WHERE nombre_usuario = ? AND contrasena = ?";

      try(Connection con = ConexionBD.conexionChelitas();
        PreparedStatement consulta = con.prepareStatement(sql)){

          consulta.setString(1, nombreUsuario);
          consulta.setString(2, contrasena);

          try(ResultSet resultado = consulta.executeQuery()){
              if (resultado.next()){
                  return new Usuario(
                          resultado.getString("nombre_usuario"),
                          resultado.getString("contrasena"));

              }
          }
      }
      return null;
    }
}