package com.control.controller;

import com.control.model.Usuario;
import com.control.model.Empleado;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class UsuarioController implements Serializable {

    private Usuario usuario = new Usuario();
    private List<Usuario> listaUsuarios = new ArrayList<>();

    public UsuarioController() {
    }

    public void guardar() {
        listaUsuarios.add(usuario);
        usuario = new Usuario();
    }

    public void limpiar() {
        usuario = new Usuario();
    }

    public void eliminar(Usuario u) {
        listaUsuarios.remove(u);
    }

    public void editar(Usuario u) {
        this.usuario = u;
    }

    public void actualizar() {
        usuario = new Usuario();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(List<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }
}