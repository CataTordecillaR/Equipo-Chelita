
package com.chelitas.chelitasrecord.Repositorio;

import com.chelitas.chelitasrecord.dao.ProductoDAO;
import com.chelitas.chelitasrecord.dao.ProductoDAOimplementacion;
import com.chelitas.chelitasrecord.modelo.Producto;
import com.chelitas.chelitasrecord.modelo.Proveedor;
import com.chelitas.chelitasrecord.modelo.EstadoProducto;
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

    public void eliminarProveedor(int idProveedor) throws SQLException {
        dao.eliminarProveedor(idProveedor);
    }

    public void cambiarEstado(String codigo, EstadoProducto nuevoEstado)
            throws SQLException {

        Producto producto = dao.buscarPorCodigo(codigo);

        if (producto == null) {
            throw new IllegalArgumentException("El producto no existe");
        }

        EstadoProducto estadoActual = producto.getEstado();

        if (estadoActual == EstadoProducto.VENDIDO) {
            throw new IllegalArgumentException(
                    "El producto ya se encuentra vendido");
        }

        if (nuevoEstado != estadoActual.siguienteEstado()) {
            throw new IllegalArgumentException(
                    "No se permite saltar ni retroceder estados");
        }

        dao.actualizarEstado(codigo, nuevoEstado);
    }
}
