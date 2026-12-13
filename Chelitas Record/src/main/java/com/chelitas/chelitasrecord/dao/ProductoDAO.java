package com.chelitas.chelitasrecord.dao;

import com.chelitas.chelitasrecord.modelo.Producto;

import java.sql.SQLException;
import com.chelitas.chelitasrecord.modelo.Proveedor;
import java.util.List;
import com.chelitas.chelitasrecord.modelo.EstadoProducto;

public interface ProductoDAO {

    // el Dao  es la lista de acciones que se hacen en la bbdd
    //Ejemplo Eliminar,listar Trae, buscar encuentra texto similar


void insertar (Producto producto) throws SQLException;

void actualizar(Producto producto) throws SQLException;

    void actualizarEstado(String codigo, EstadoProducto estado)
            throws SQLException;

void eliminar(String codigo) throws SQLException;

Producto buscarPorCodigo(String codigo)throws SQLException;

List<Producto> listar() throws SQLException;

List<Producto> buscar(String texto) throws SQLException;

List<Proveedor> listarProveedores() throws SQLException;

void insertarProveedor(Proveedor proveedor) throws SQLException;

void eliminarProveedor(int idProveedor) throws SQLException;
}
