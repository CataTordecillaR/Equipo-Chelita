package com.chelitas.chelitasrecord.modelo;

public class Usuario {

    private String nombreUsuario;
    private String contrasenaUsuario;

    public Usuario(String nombreUsuario, String contrasenaUsuario) {
        setNombreUsuario(nombreUsuario);
        setContrasenaUsuario(contrasenaUsuario);
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
      if (nombreUsuario == null || nombreUsuario.trim().isEmpty()){
      throw new IllegalArgumentException("El nombre de usuario no puede estar vacio");
      }
      this.nombreUsuario = nombreUsuario;
    }

    public String getContrasenaUsuario() {
        return contrasenaUsuario;
    }

    public void setContrasenaUsuario(String contrasenaUsuario) {
      if (contrasenaUsuario == null || contrasenaUsuario.trim().isEmpty()){
      throw new IllegalArgumentException("La contraseña no puede estar vacia");
      }
      this.contrasenaUsuario = contrasenaUsuario;
    }
}
