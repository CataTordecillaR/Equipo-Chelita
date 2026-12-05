package com.chelitas.chelitasrecord.modelo;

public class AlbumDigital extends Producto {

    private String formato;
    private int tamanoMB;

    public AlbumDigital(String codigo, String titulo, String artista, int anioLanzamiento, double precioBase, EstadoProducto estado, Proveedor proveedor, String formato, int tamanoMB) {
        super(codigo, titulo, artista, anioLanzamiento, precioBase, estado, proveedor);

        if (!codigo.startsWith("DIG")){
            throw new IllegalArgumentException("El codigo debe ser DIG, para digital");
        }
        setFormato(formato);
        setTamanoMB(tamanoMB);
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
      if (formato == null || formato.trim().isEmpty()){
        throw new IllegalArgumentException("El formato no puede estar vacio");
      }
      this.formato = formato;
    }



    public int getTamanoMB() {
        return tamanoMB;
    }

    public void setTamanoMB(int tamanoMB) {
      if (tamanoMB < 1 || tamanoMB > 5000){
          throw new IllegalArgumentException("El tamaño debe ser entre 1 a 5000 Mb");
      }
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
