package com.control.model;

import java.io.Serializable;

public class Usuario implements Serializable {

    private int idUsuario;
    private String username;
    private String password;
    private String rol;
    private boolean activo;
    private Integer idEmpleado;
    private Empleado empleado;

    public Usuario() {
        this.activo = true;
    }

    public Usuario(int idUsuario, String username, String password, String rol,
                   boolean activo, Integer idEmpleado, Empleado empleado) {
        this.idUsuario = idUsuario;
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.activo = activo;
        this.idEmpleado = idEmpleado;
        this.empleado = empleado;
    }

    public boolean esAdmin() {
        return "ADMIN".equalsIgnoreCase(rol) || "Administrador".equalsIgnoreCase(rol);
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Integer getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Integer idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
        if (empleado != null) {
            this.idEmpleado = empleado.getId();
        }
    }
}