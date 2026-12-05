package com.chelitas.chelitasrecord.modelo;


//vittoco nota, esta clase sirve para avisar que un dato no cumplen,mas que nada errores de validacion, datos mal egresados
public class ValidacionException extends Exception{

    public ValidacionException(String mensaje){
        super(mensaje);
    }

}
