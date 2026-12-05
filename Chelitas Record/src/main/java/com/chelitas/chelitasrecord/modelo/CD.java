package com.chelitas.chelitasrecord.modelo;

import com.chelitas.chelitasrecord.interfaces.Coleccionable;

public class CD extends Producto implements Coleccionable {

    private int cantidadDiscos;
    private String edicion;

    public CD(String codigo, String titulo, String artista, int anioLanzamiento, double precioBase, EstadoProducto estado, Proveedor proveedor, int cantidadDiscos, String edicion) {
        super(codigo, titulo, artista, anioLanzamiento, precioBase, estado, proveedor);

        if (!codigo.startsWith("CD")) {
            throw new IllegalArgumentException("El codigo de los discos deben ser CD");
        }

        setCantidadDiscos(cantidadDiscos);
        setEdicion(edicion);
    }



    public int getCantidadDiscos() {
        return cantidadDiscos;
    }

    public void setCantidadDiscos(int cantidadDiscos) {
       if (cantidadDiscos < 1 || cantidadDiscos > 10){
           throw new IllegalArgumentException("la cantidad de disco debe estar entre 1 a 10");
       }this.cantidadDiscos = cantidadDiscos;
    }



    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
       if (edicion == null || edicion.trim().isEmpty()){
           throw new IllegalArgumentException("La edicion no puede estar vacia");
        }
        this.edicion = edicion;
    }



    @Override
    public double calcularPrecioFinal() {

        double precio = getPrecioBase();


        //vittoco nota,aqui el -1 es por que, si compras 1 ese seria el base, pero si compras 2, se le resta 1 y suma un extra de 1500
        if(cantidadDiscos > 1){
            int discosExtras = cantidadDiscos -1;
            precio = precio + discosExtras * 1500;
        }

        return precio;
    }

    @Override
    public boolean esEdicionLimitada() {
        return edicion.equalsIgnoreCase("Limitada");
    }
}
