package com.chelitas.chelitasrecord.dao;

import com.chelitas.chelitasrecord.modelo.Producto;
import com.chelitas.chelitasrecord.modelo.Vinilo;
import com.chelitas.chelitasrecord.modelo.CD;
import com.chelitas.chelitasrecord.modelo.Casete;
import com.chelitas.chelitasrecord.modelo.EstadoProducto;
import com.chelitas.chelitasrecord.modelo.Proveedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOimplementacion implements ProductoDAO{


    @Override
    public void insertar(Producto producto) throws SQLException {

        String tipo;

        if (producto instanceof Vinilo) {
            tipo = "VINILO";
        } else if (producto instanceof CD) {
            tipo = "CD";
        } else if (producto instanceof Casete) {
            tipo = "CASETE";
        } else {
            throw new IllegalArgumentException(
                    "Tipo de producto no válido"
            );
        }

        String sql = "INSERT INTO producto (codigo, tipo, titulo, artista, anio_lanzamiento, precio_base, estado, id_proveedor) VALUES (?, ?, ?, ?, ?, ?, ?,?)";

        try (Connection con = ConexionBD.conexionChelitas();
             PreparedStatement consulta = con.prepareStatement(sql)) {
            consulta.setString(1, producto.getCodigo());
            consulta.setString(2, tipo);
            consulta.setString(3, producto.getTitulo());
            consulta.setString(4, producto.getArtista());
            consulta.setInt(5, producto.getAnioLanzamiento());
            consulta.setDouble(6, producto.getPrecioBase());
            consulta.setString(7, producto.getEstado().name());
            consulta.setInt(8, producto.getProveedor().getIdProveedor());

            consulta.executeUpdate();

            if (producto instanceof Vinilo) {
                Vinilo v = (Vinilo) producto;

                String sqlVinilo = "INSERT INTO vinilo (codigo, rpm, pulgadas) VALUES (?, ?, ?)";

                try (PreparedStatement consultaVinilo = con.prepareStatement(sqlVinilo)) {
                    consultaVinilo.setString(1, v.getCodigo());
                    consultaVinilo.setInt(2, v.getRpm());
                    consultaVinilo.setInt(3, v.getPulgadas());
                    consultaVinilo.executeUpdate();

                }

            } else if (producto instanceof CD) {
                CD c = (CD) producto;

                String sqlCd = "INSERT INTO cd (codigo, cantidad_discos, edicion) VALUES (?, ?, ?)";

                try (PreparedStatement consultaCD = con.prepareStatement(sqlCd)) {
                    consultaCD.setString(1, c.getCodigo());
                    consultaCD.setInt(2, c.getCantidadDiscos());
                    consultaCD.setString(3, c.getEdicion());
                    consultaCD.executeUpdate();
                }

            } else if (producto instanceof Casete) {
                Casete cas = (Casete) producto;

                String sqlCasete = "INSERT INTO casete (codigo, tipo_cinta, duracion_min) VALUES (?, ?, ?)";

                try (PreparedStatement consultaCasete = con.prepareStatement(sqlCasete)) {
                    consultaCasete.setString(1, cas.getCodigo());
                    consultaCasete.setString(2, cas.getTipoCinta());
                    consultaCasete.setInt(3, cas.getDuracionMin());
                    consultaCasete.executeUpdate();
                }

            }
        }
    }


    @Override
    public void actualizar(Producto producto) throws SQLException {

        String sql = "UPDATE producto SET titulo = ?, artista = ?, anio_lanzamiento = ?, precio_base = ?, estado = ?, id_proveedor = ? WHERE codigo = ?";

        try(Connection con = ConexionBD.conexionChelitas();
            PreparedStatement consulta = con.prepareStatement(sql)){

            consulta.setString(1, producto.getTitulo());
            consulta.setString(2, producto.getArtista());
            consulta.setInt(3, producto.getAnioLanzamiento());
            consulta.setDouble(4, producto.getPrecioBase());
            consulta.setString(5,producto.getEstado().name());
            consulta.setInt(6, producto.getProveedor().getIdProveedor());
            consulta.setString(7, producto.getCodigo());

            consulta.executeUpdate();

            if(producto instanceof Vinilo){
                Vinilo v = (Vinilo) producto;
                String sqlVinilo = "UPDATE vinilo SET rpm = ?, pulgadas = ? WHERE codigo = ?";

                try(PreparedStatement consultaVinilo = con.prepareStatement(sqlVinilo)){
                    consultaVinilo.setInt(1, v.getRpm());
                    consultaVinilo.setInt(2, v.getPulgadas());
                    consultaVinilo.setString(3, v.getCodigo());
                    consultaVinilo.executeUpdate();

                }

            }else if (producto instanceof CD) {
                CD c = (CD) producto;

                String sqlCd = "UPDATE cd SET cantidad_discos = ?, edicion = ? WHERE codigo = ?";

                try (PreparedStatement consultaCD = con.prepareStatement(sqlCd)) {
                    consultaCD.setInt(1, c.getCantidadDiscos());
                    consultaCD.setString(2, c.getEdicion());
                    consultaCD.setString(3, c.getCodigo());
                    consultaCD.executeUpdate();
                }

            } else if (producto instanceof Casete) {
                Casete cas = (Casete) producto;

                String sqlCasete = "UPDATE casete SET tipo_cinta = ?, duracion_min = ? WHERE codigo = ?";

                try (PreparedStatement consultaCasete = con.prepareStatement(sqlCasete)) {
                    consultaCasete.setString(1, cas.getTipoCinta());
                    consultaCasete.setInt(2, cas.getDuracionMin());
                    consultaCasete.setString(3, cas.getCodigo());
                    consultaCasete.executeUpdate();
                }

            }

        }
    }



    @Override
    public void eliminar(String codigo) throws SQLException {

        String sql = "DELETE FROM producto WHERE codigo = ?";

        try(Connection con = ConexionBD.conexionChelitas();
            PreparedStatement consulta = con.prepareStatement(sql)){

                consulta.setString(1, codigo);
                consulta.executeUpdate();

        }
    }




    @Override
    public Producto buscarPorCodigo(String codigo) throws SQLException {
      String sql= "SELECT * FROM producto WHERE codigo = ?";

      try(Connection con = ConexionBD.conexionChelitas();
          PreparedStatement consulta = con.prepareStatement(sql)){

              consulta.setString(1, codigo);

              try(ResultSet resultado = consulta.executeQuery()) {
                  if (resultado.next()){
                      return crearProducto(con, resultado);
                  }
              }
        }
          return null;
    }




    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto ORDER BY codigo";

        try (Connection con = ConexionBD.conexionChelitas();
             PreparedStatement consulta = con.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {
                productos.add(crearProducto(con, resultado));
            }
        }
        return productos;
    }



    @Override
    public List<Producto> buscar(String texto) throws SQLException {

        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT producto.* FROM producto " +
                "JOIN proveedor ON producto.id_proveedor = proveedor.id_proveedor " +
                "WHERE producto.codigo LIKE ? " +
                "OR proveedor.nombre LIKE ? " +
                "OR producto.titulo LIKE ? " +
                "OR producto.artista LIKE ? " +
                "ORDER BY producto.codigo";

        try (Connection con = ConexionBD.conexionChelitas();
             PreparedStatement consulta = con.prepareStatement(sql)) {

            consulta.setString(1, "%" + texto + "%");
            consulta.setString(2, "%" + texto + "%");
            consulta.setString(3, "%" + texto + "%");
            consulta.setString(4, "%" + texto + "%");

            try (ResultSet resultado = consulta.executeQuery()) {
                while (resultado.next()) {
                    productos.add(crearProducto(con, resultado));
                }
            }
        }

        return productos;
    }

    private Proveedor buscarProveedor(Connection con, int idProveedor) throws SQLException{
        String sql = "SELECT * FROM proveedor WHERE id_proveedor = ?";

        try(PreparedStatement consulta = con.prepareStatement(sql)){
            consulta.setInt(1, idProveedor);

            try(ResultSet resultado = consulta.executeQuery()){
                resultado.next();

                return new Proveedor(
                        resultado.getInt("id_proveedor"),
                        resultado.getString("telefono"),
                        resultado.getString("pais"),
                        resultado.getString("nombre"));
            }
        }
    }



    private Producto crearProducto(Connection con, ResultSet resultado) throws SQLException{
        String codigo =resultado.getString("codigo");
        String tipo = resultado.getString("tipo");
        String titulo = resultado.getString("titulo");
        String artista = resultado.getString("artista");
        int anio = resultado.getInt("anio_lanzamiento");
        double precio = resultado.getDouble("precio_base");
        EstadoProducto estado = EstadoProducto.valueOf(resultado.getString("estado"));
        Proveedor proveedor = buscarProveedor(con, resultado.getInt("id_proveedor"));

        if(tipo.equals("VINILO")){
            String sql = "SELECT * FROM vinilo WHERE codigo = ?";

            try(PreparedStatement consulta = con.prepareStatement(sql)){
                consulta.setString(1, codigo);

                try(ResultSet datos = consulta.executeQuery()){
                    datos.next();
                    return new Vinilo(codigo, titulo, artista, anio, precio, estado, proveedor, datos.getInt("rpm"), datos.getInt("pulgadas"));
                }
            }

        } else if (tipo.equals("CD")) {
            String sql = "SELECT * FROM cd WHERE codigo = ?";
            try(PreparedStatement consulta = con.prepareStatement(sql)){
                consulta.setString(1, codigo);

                try(ResultSet datos = consulta.executeQuery()){
                datos.next();
                return new CD(codigo, titulo, artista, anio, precio, estado, proveedor, datos.getInt("cantidad_discos"), datos.getString("edicion"));
                }
            }

        } else if (tipo.equals("CASETE")) {
            String sql = "SELECT * FROM casete WHERE codigo = ?";
            try(PreparedStatement consulta = con.prepareStatement(sql)){
                consulta.setString(1, codigo);

                try(ResultSet datos = consulta.executeQuery()){
                    datos.next();

                    return new Casete(codigo, titulo, artista, anio, precio, estado, proveedor, datos.getString("tipo_cinta"), datos.getInt("duracion_min"));

                }
            }


        }else {
        throw  new IllegalArgumentException("El tipo de producto es desconocido.. ");
        }
    }
    @Override
    public List<Proveedor> listarProveedores() throws SQLException {

        List<Proveedor> proveedores = new ArrayList<>();

        String sql = "SELECT * FROM proveedor ORDER BY nombre";

        try (Connection con = ConexionBD.conexionChelitas();
             PreparedStatement consulta = con.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                Proveedor proveedor = new Proveedor(
                        resultado.getInt("id_proveedor"),
                        resultado.getString("telefono"),
                        resultado.getString("pais"),
                        resultado.getString("nombre")
                );

                proveedores.add(proveedor);
            }
        }

        return proveedores;
    }

    @Override
    public void insertarProveedor(Proveedor proveedor) throws SQLException {

        String sql = "INSERT INTO proveedor (nombre, pais, telefono) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.conexionChelitas();
             PreparedStatement consulta = con.prepareStatement(sql)) {

            consulta.setString(1, proveedor.getNombre());
            consulta.setString(2, proveedor.getPais());
            consulta.setString(3, proveedor.getTelefono());

            consulta.executeUpdate();
        }
    }

    @Override
    public void actualizarEstado(String codigo, EstadoProducto estado)
            throws SQLException {

        String sql = "UPDATE producto SET estado = ? WHERE codigo = ?";

        try (Connection con = ConexionBD.conexionChelitas();
             PreparedStatement consulta = con.prepareStatement(sql)) {

            consulta.setString(1, estado.name());
            consulta.setString(2, codigo);

            int filas = consulta.executeUpdate();

            if (filas == 0) {
                throw new SQLException("No se encontro el producto");
            }
        }
    }

    @Override
    public void eliminarProveedor(int idProveedor) throws SQLException {

        String sql = "DELETE FROM proveedor WHERE id_proveedor = ?";

        try (Connection con = ConexionBD.conexionChelitas();
             PreparedStatement consulta = con.prepareStatement(sql)) {

            consulta.setInt(1, idProveedor);

            int filas = consulta.executeUpdate();

            if (filas == 0) {
                throw new SQLException("No se encontro el proveedor");
            }
        }
    }

}