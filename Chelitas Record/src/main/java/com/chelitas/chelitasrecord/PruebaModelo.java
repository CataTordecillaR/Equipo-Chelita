package com.chelitas.chelitasrecord;

import com.chelitas.chelitasrecord.interfaces.Coleccionable;
import com.chelitas.chelitasrecord.modelo.*;

import java.util.ArrayList;
import java.util.List;

public class PruebaModelo {

    public static void main(String[] args) {

        Proveedor proveedor = new Proveedor(1, "912345678", "Chile", "Discos Sur");

        // una lista de Producto que guarda hijos distintos (polimorfismo)
        List<Producto> productos = new ArrayList<>();

        productos.add(new Vinilo("VIN-0001", "Thriller", "Michael Jackson", 1982, 15000,
                EstadoProducto.INGRESADO, proveedor, 33, 12));

        productos.add(new CD("CD-0001", "Abbey Road", "The Beatles", 1969, 10000,
                EstadoProducto.DISPONIBLE, proveedor, 2, "Limitada"));

        productos.add(new Casete("CAS-0001", "Nevermind", "Nirvana", 1991, 8000,
                EstadoProducto.INGRESADO, proveedor, "Metal", 45));

        productos.add(new AlbumDigital("DIG-0001", "Random Access Memories", "Daft Punk", 2013, 5000,
                EstadoProducto.INGRESADO, proveedor, "FLAC", 800));

        // cada hijo calcula su precio a su manera
        for (Producto p : productos) {
            System.out.println(p.getCodigo() + " - " + p.getTitulo() + " -> precio final: " + p.calcularPrecioFinal());

            // solo algunos son coleccionables
            if (p instanceof Coleccionable) {
                Coleccionable c = (Coleccionable) p;
                System.out.println("   edicion limitada: " + c.esEdicionLimitada());
            }
        }

        // prueba de la sobrecarga: precio de 3 unidades del primer producto
        System.out.println("3 unidades del primero: " + productos.get(0).calcularPrecioFinal(3));

        // prueba de una excepcion: codigo mal escrito
        try {
            new Vinilo("VIN001", "Prueba", "Alguien", 2000, 5000,
                    EstadoProducto.INGRESADO, proveedor, 33, 12);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }
}