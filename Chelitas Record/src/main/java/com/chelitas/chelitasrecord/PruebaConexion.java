package com.chelitas.chelitasrecord;

import com.chelitas.chelitasrecord.dao.ConexionBD;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {
        try (Connection con = ConexionBD.conexionChelitas()) {
            System.out.println("Conexion exitosa.. ");
        } catch (SQLException e) {
            System.out.println("Error de conexion... " + e.getMessage());
        }
    }
}