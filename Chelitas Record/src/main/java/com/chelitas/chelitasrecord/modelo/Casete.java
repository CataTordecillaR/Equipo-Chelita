package com.chelitas.chelitasrecord.modelo;

public class Casete extends Producto{

    private String tipoCinta;
    private int duracionMin;

    public Casete(String codigo, double precioBase, int anioLanzamiento, String artista, String titulo, String tipoCinta, int duracionMin) {
        super(codigo, precioBase, anioLanzamiento, artista, titulo);
        this.tipoCinta = tipoCinta;
        this.duracionMin = duracionMin;
    }

    public String getTipoCinta() {
        return tipoCinta;
    }

    public void setTipoCinta(String tipoCinta) {
        this.tipoCinta = tipoCinta;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }

    //vittoco nota, si la cinta es de metal cuesta mas
    @Override
    public double calcularPrecioFinal() {
        double precio = getPrecioBase();
        if(tipoCinta.equalsIgnoreCase("Metal")){
            precio = precio + 1000;
        }

        return precio;
    }
}
