package com.chelitas.chelitasrecord.dao;

import com.chelitas.chelitasrecord.modelo.Producto;

import java.sql.SQLException;
import java.util.List;

public interface ProductoDAO {

    // Vittoco nota, el Dao  es la lista de acciones que se hacen en la bede
    //Ejemplo Eliminar,listar Trae, buscar encuentra texto similar


void insertar (Producto producto) throws SQLException;

void actualizar(Producto producto) throws SQLException;

void eliminar(String codigo) throws SQLException;

Producto buscarPorCodigo(String codigo)throws SQLException;

List<Producto> listar() throws SQLException;

List<Producto> buscar(String texto) throws SQLException;

}
