package com.chelitas.chelitasrecord.modelo;

//creamos una entidad para el negocio, ya que al registrar un producto e asocia a esta entidad
public class Proveedor {

    private int idProveedor;
    private String nombre;
    private String pais;
    private String telefono;

    public Proveedor(int idProveedor, String telefono, String pais, String nombre) {
        setIdProveedor(idProveedor);
        this.telefono = telefono;
        this.pais = pais;
        setNombre(nombre);
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }



    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }



    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
      if (idProveedor <0){
          throw new IllegalArgumentException("El id del proveedor no puede ser negativo");
      }
      this.idProveedor = idProveedor;
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
      if (nombre == null || nombre.trim().isEmpty()){
          throw new IllegalArgumentException("El nombre del proveedor no puede estar vacio");
      } this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

}
