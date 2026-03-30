package com.control.model;

import java.io.Serializable;

public class Empleado implements Serializable {

    private Integer id;
    private String nombre;
    private String apellido;
    private String identidad;
    private String puesto;

    // 2. El Constructor vacío
    public Empleado() {
    }

    // 3. Los Getters y Setters (Los métodos)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getIdentidad() {
        return identidad;
    }

    public void setIdentidad(String identidad) {
        this.identidad = identidad;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
}