package com.chelitas.chelitasrecord.modelo;

public enum EstadoProducto {

    INGRESADO,
    DISPONIBLE,
    RESERVADO,
    VENDIDO;

    public EstadoProducto siguienteEstado() {
        switch (this) {
            case INGRESADO:
                return DISPONIBLE;

            case DISPONIBLE:
                return RESERVADO;

            case RESERVADO:
                return VENDIDO;

            default:
                throw new IllegalStateException(
                        "El producto ya se encuentra vendido");
        }
    }
}