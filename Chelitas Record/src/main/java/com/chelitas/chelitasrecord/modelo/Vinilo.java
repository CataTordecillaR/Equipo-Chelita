package com.chelitas.chelitasrecord.modelo;

public class Vinilo extends Producto {

    private int rpm;
    private int pulgadas;

    public Vinilo(String codigo, double precioBase, int anioLanzamiento, String artista, String titulo, int rpm, int pulgadas) {
        super(codigo, precioBase, anioLanzamiento, artista, titulo);
        this.rpm = rpm;
        this.pulgadas = pulgadas;
    }

    public int getRpm() {
        return rpm;
    }

    public void setRpm(int rpm) {
        this.rpm = rpm;
    }

    public int getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(int pulgadas) {
        this.pulgadas = pulgadas;
    }


    @Override
    public double calcularPrecioFinal() {
        double precio = getPrecioBase();

        //vittoco nota, si las pulgadas del vinilo mas o igual a 12 cuesta mas
        if(pulgadas == 12){
            precio = precio + 2000;
        }

        // vittoco nota, aqui si el rpm es mayor o igual a 78 se cobra mas
        if (rpm == 78){
            precio = precio + 3000;
        }
        return precio;
    }
}
