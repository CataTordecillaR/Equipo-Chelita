package com.chelitas.chelitasrecord.modelo;

import com.chelitas.chelitasrecord.interfaces.Coleccionable;

public class Casete extends Producto implements Coleccionable {

    private String tipoCinta;
    private int duracionMin;

    public Casete(String codigo, String titulo, String artista, int anioLanzamiento, double precioBase, EstadoProducto estado, Proveedor proveedor, String tipoCinta, int duracionMin) {
        super(codigo, titulo, artista, anioLanzamiento, precioBase, estado, proveedor);

        if (!codigo.startsWith("CAS")){
            throw new IllegalArgumentException("El Codigo debe ser CAS");
        }

        setTipoCinta(tipoCinta);
        setDuracionMin(duracionMin);
    }

    public String getTipoCinta() {
        return tipoCinta;
    }

    public void setTipoCinta(String tipoCinta) {
       if (tipoCinta == null || tipoCinta.trim().isEmpty()){
       throw new IllegalArgumentException("El tipo de cinta no puede estar vacio");
       }
       this.tipoCinta = tipoCinta;
    }



    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
      if (duracionMin < 1 || duracionMin > 360){
          throw new IllegalArgumentException("La duracion debe estar entre 1 a 360 minutos");
      } this.duracionMin = duracionMin;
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

    @Override
    public boolean esEdicionLimitada() {
        return tipoCinta.equalsIgnoreCase("Metal");
    }
}
