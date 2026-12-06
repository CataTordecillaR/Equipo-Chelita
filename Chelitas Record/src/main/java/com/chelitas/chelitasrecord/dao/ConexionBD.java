package com.chelitas.chelitasrecord.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL ="jdbc:mysql://localhost:3306/chelitas_record";
    private static final String USUARIO ="root";
    private static final String CLAVE = "";

    public static Connection conexionChelitas () throws SQLException{
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }


}
