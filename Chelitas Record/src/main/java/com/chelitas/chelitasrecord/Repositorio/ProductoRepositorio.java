
package com.chelitas.chelitasrecord.Repositorio;

import com.chelitas.chelitasrecord.dao.ProductoDAO;
import com.chelitas.chelitasrecord.dao.ProductoDAOimplementacion;
import com.chelitas.chelitasrecord.modelo.Producto;
import com.chelitas.chelitasrecord.modelo.Proveedor;

import java.sql.SQLException;
import java.util.List;

//el repositorio sirve para ver nombres, pero no mira que hay en la implementaciones
// es decir el repositorio, trabaja con el interface, pero no sabe como funciona

public class ProductoRepositorio {

    private ProductoDAO dao = new ProductoDAOimplementacion();

    public void guardar(Producto producto) throws SQLException {
        if (dao.buscarPorCodigo(producto.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un producto con el codigo " + producto.getCodigo());
        }
        dao.insertar(producto);
    }

    public void modificar(Producto producto) throws SQLException {
        dao.actualizar(producto);
    }

    public void eliminar(String codigo) throws SQLException {
        dao.eliminar(codigo);
    }

    public Producto buscarPorCodigo(String codigo) throws SQLException {
        return dao.buscarPorCodigo(codigo);
    }

    public List<Producto> obtenerTodos() throws SQLException {
        return dao.listar();
    }

    public List<Producto> buscar(String texto) throws SQLException {
        return dao.buscar(texto);
    }

    public List<Proveedor> obtenerProveedores() throws SQLException {
        return dao.listarProveedores();
    }

    public void guardarProveedor(Proveedor proveedor) throws SQLException {
        dao.insertarProveedor(proveedor);
    }
}
