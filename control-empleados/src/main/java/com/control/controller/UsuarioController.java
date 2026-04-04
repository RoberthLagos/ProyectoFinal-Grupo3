package com.control.controller;

import com.control.BaseDeDatos.BaseDeDatos;
import com.control.model.Usuario;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class UsuarioController implements Serializable {

    private Usuario nuevoUsuario;
    private Usuario usuarioSeleccionado;
    private List<Usuario> listaUsuarios;

    @PostConstruct
    public void init() {
        nuevoUsuario = new Usuario();
        usuarioSeleccionado = new Usuario();
        listaUsuarios = new ArrayList<>();
        cargarUsuarios();
    }

    public void cargarUsuarios() {
        BaseDeDatos db = new BaseDeDatos();
        listaUsuarios = db.listarUsuarios();

        if (listaUsuarios == null) {
            listaUsuarios = new ArrayList<>();
        }
    }

    public void guardar() {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.insertarUsuario(nuevoUsuario);

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Usuario guardado"));
            nuevoUsuario = new Usuario();
            cargarUsuarios();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo guardar"));
        }
    }

    public void editar() {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.actualizarUsuario(usuarioSeleccionado);

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Usuario actualizado"));
            usuarioSeleccionado = new Usuario();
            cargarUsuarios();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo actualizar"));
        }
    }

    public void eliminar(Usuario u) {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.eliminarUsuario(u.getIdUsuario());

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Usuario eliminado"));
            cargarUsuarios();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo eliminar"));
        }
    }

    public void seleccionar(Usuario u) {
        usuarioSeleccionado = u;
    }

    public void limpiar() {
        nuevoUsuario = new Usuario();
    }

    public Usuario getNuevoUsuario() {
        return nuevoUsuario;
    }

    public void setNuevoUsuario(Usuario nuevoUsuario) {
        this.nuevoUsuario = nuevoUsuario;
    }

    public Usuario getUsuarioSeleccionado() {
        return usuarioSeleccionado;
    }

    public void setUsuarioSeleccionado(Usuario usuarioSeleccionado) {
        this.usuarioSeleccionado = usuarioSeleccionado;
    }

    public List<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(List<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }
}