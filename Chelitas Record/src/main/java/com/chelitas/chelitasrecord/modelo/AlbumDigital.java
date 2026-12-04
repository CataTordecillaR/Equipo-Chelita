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

    //Vittoco nota, aqui se hace un descuento del 20%, ademas si el audio es .flac o wav, se suma 1000 extra
    @Override
    public double calcularPrecioFinal() {
        double precio = getPrecioBase() * 0.8;

        if(formato.equalsIgnoreCase("FLAC") || formato.equalsIgnoreCase("WAV")){
            precio = precio + 1000;
        }
        return precio;
    }
}
