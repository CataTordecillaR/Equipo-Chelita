package com.chelitas.chelitasrecord.modelo;

import com.chelitas.chelitasrecord.interfaces.Coleccionable;

public class Vinilo extends Producto implements Coleccionable {

    private int rpm;
    private int pulgadas;

    public Vinilo(String codigo, String titulo, String artista, int anioLanzamiento, double precioBase, EstadoProducto estado, Proveedor proveedor, int rpm, int pulgadas) {
        super(codigo, titulo, artista, anioLanzamiento, precioBase, estado, proveedor);


        // vittoco nota, si el codigo NO inicia con VIN, da la excpecion
       if (!codigo.startsWith("VIN")){
           throw new IllegalArgumentException("El codigo debe iniciar con VIN");
       }

        setRpm(rpm);
        setPulgadas(pulgadas);
    }

    public int getRpm() {
        return rpm;
    }

    public void setRpm(int rpm) {
        if(rpm < 10 || rpm > 80){
            throw new IllegalArgumentException("el Revolucion por minuto debe estar entre 10 a 80");
        }
        this.rpm = rpm;
    }



    public int getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(int pulgadas) {
        if (pulgadas < 5 || pulgadas > 15){
            throw new IllegalArgumentException("Las pulgadas deben estar entre 5 y 15");
        }
        this.pulgadas = pulgadas;
    }



    @Override
    public double calcularPrecioFinal() {
        double precio = getPrecioBase();

        //vittoco nota, si las pulgadas son 12 o mas, cuesta mas
        if(pulgadas == 12){
            precio = precio + 2000;
        }

        // vittoco nota, aqui si igual a 78 o mas, se cobra un extra
        if (rpm == 78){
            precio = precio + 3000;
        }
        return precio;
    }



    @Override
    public boolean esEdicionLimitada() {
        return rpm == 78;
    }
}
