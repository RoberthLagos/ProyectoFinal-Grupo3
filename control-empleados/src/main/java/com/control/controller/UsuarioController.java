package com.control.controller;

import com.control.model.Empleado;
import com.control.model.Usuario;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;

@Named
@SessionScoped
public class UsuarioController implements Serializable {

    private Usuario usuarioActual;

    public UsuarioController() {
    }

    @PostConstruct
    public void init() {
        usuarioActual = new Usuario();

        // DATOS DE PRUEBA
        // Esto te sirve mientras conectas el login y la base de datos.
        usuarioActual.setIdUsuario(1);
        usuarioActual.setUsername("admin");
        usuarioActual.setPassword("1234");
        usuarioActual.setRol("Administrador");
        usuarioActual.setActivo(true);

        Empleado empleado = new Empleado();
        empleado.setId(1);
        empleado.setNombre("Juan");
        empleado.setApellido("Pérez");
        empleado.setIdentidad("0801-2000-12345");
        empleado.setPuesto("Administrador");

        usuarioActual.setEmpleado(empleado);
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void setUsuarioActual(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
    }
}