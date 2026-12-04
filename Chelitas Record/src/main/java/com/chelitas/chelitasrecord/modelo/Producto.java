package com.chelitas.chelitasrecord.modelo;

public abstract class Producto {

private final String codigo;
private String titulo;
private String artista;
private int anioLanzamiento;
private double precioBase;

    public Producto(String codigo, double precioBase, int anioLanzamiento, String artista, String titulo) {
        this.codigo = codigo;
        this.precioBase = precioBase;
        this.anioLanzamiento = anioLanzamiento;
        this.artista = artista;
        this.titulo = titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public abstract double calcularPrecioFinal();


    //vittoco nota, sirve para calcular mas de un producto, es decir si lleva 2 o mas
    public double calcularPrecioFinal(int cantidad){
        return calcularPrecioFinal() * cantidad;
    }


}
