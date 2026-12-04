package com.chelitas.chelitasrecord.modelo;

public class AlbumDigital extends Producto {

    private String formato;
    private int tamanoMB;

    public AlbumDigital(String codigo, double precioBase, int anioLanzamiento, String artista, String titulo, String formato, int tamanoMB) {
        super(codigo, precioBase, anioLanzamiento, artista, titulo);
        this.formato = formato;
        this.tamanoMB = tamanoMB;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public int getTamanoMB() {
        return tamanoMB;
    }

    public void setTamanoMB(int tamanoMB) {
        this.tamanoMB = tamanoMB;
    }

    @Override
    public double calcularPrecioFinal() {
        return 0;
    }
}
