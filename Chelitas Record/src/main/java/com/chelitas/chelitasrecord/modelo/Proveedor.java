package com.chelitas.chelitasrecord.modelo;

//vittoco nota, creamos una entidad para el negocio, ya que al registrar un producto e asocia a esta entidad
public class Proveedor {

    private int idProveedor;
    private String nombre;
    private String pais;
    private String telefono;

    public Proveedor(int idProveedor, String telefono, String pais, String nombre) {
        this.idProveedor = idProveedor;
        this.telefono = telefono;
        this.pais = pais;
        this.nombre = nombre;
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
        this.idProveedor = idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
