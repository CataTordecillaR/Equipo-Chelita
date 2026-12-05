package com.chelitas.chelitasrecord.modelo;

public abstract class Producto {

    //vittoco nota, aqui colocamos final por que el codigo que se asigna es unico, por eso tampoco no tiene setter
private final String codigo;
private String titulo;
private String artista;
private int anioLanzamiento;
private double precioBase;

private EstadoProducto estado;
private Proveedor proveedor;

    public Producto(String codigo, String titulo, String artista, int anioLanzamiento, double precioBase, EstadoProducto estado, Proveedor proveedor) {

        if (codigo == null || !codigo.matches("(VIN|CD|CAS|DIG)-[0-9]{4}")){
            throw new IllegalArgumentException("El Registro debe ser, VIN-0001, CD-0001, CAS-0001, DIG-0001");
        }

        this.codigo = codigo;
        setTitulo(titulo);
        setArtista(artista);
        setAnioLanzamiento(anioLanzamiento);
        setPrecioBase(precioBase);
        setEstado(estado);
        setProveedor(proveedor);
    }


    public String getCodigo() {
        return codigo;
    }


    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase){
        if (precioBase < 1000 || precioBase > 100000){
            throw new IllegalArgumentException("El precio, debe estar entre 1.000 a 100.000");
        }
        this.precioBase = precioBase;
    }



    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {
        if (anioLanzamiento < 1950 || anioLanzamiento > 2027){
            throw new IllegalArgumentException("El año debe estar entre 1950 y 2027");
        }
        this.anioLanzamiento = anioLanzamiento;
    }



    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
       if (artista == null || artista.trim().isEmpty()){
       throw new IllegalArgumentException("El artista no puede estar vacio");
       }
       this.artista = artista;
    }



    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()){
            throw new IllegalArgumentException("El titulo no puede estar vacio");
        }
        this.titulo = titulo;
    }



    public EstadoProducto getEstado() {
        return estado;
    }

    public void setEstado(EstadoProducto estado) {
       if (estado == null){
       throw new IllegalArgumentException("Debe eligir un estado del producto");
       }
       this.estado = estado;
    }



    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        if(proveedor == null){
            throw new IllegalArgumentException("El producto debe estar asociado a un proveedor");
        }
        this.proveedor = proveedor;
    }



    public abstract double calcularPrecioFinal();


    //vittoco nota, sirve para calcular mas de un producto, es decir si lleva 2 o mas
    public double calcularPrecioFinal(int cantidad){
        return calcularPrecioFinal() * cantidad;
    }


}
