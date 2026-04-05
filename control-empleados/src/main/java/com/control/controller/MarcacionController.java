package com.control.controller;
import com.control.model.Usuario;

import com.control.BaseDeDatos.BaseDeDatos;
import com.control.model.Marcacion;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Named
@SessionScoped
public class MarcacionController implements Serializable {

    private Marcacion nuevaMarcacion;
    private Marcacion marcacionSeleccionada;
    private List<Marcacion> listaMarcaciones;

    @PostConstruct
    public void init() {
        nuevaMarcacion = new Marcacion();
        marcacionSeleccionada = new Marcacion();
        listaMarcaciones = new ArrayList<>();
        cargarMarcaciones();
    }

    public void cargarMarcaciones() {
        BaseDeDatos db = new BaseDeDatos();

        FacesContext context = FacesContext.getCurrentInstance();
        Usuario usuarioLogueado = (Usuario) context.getExternalContext()
                .getSessionMap().get("usuarioLogueado");

        if (usuarioLogueado != null) {
            if (usuarioLogueado.getRol() != null
                    && usuarioLogueado.getRol().equalsIgnoreCase("admin")) {
                listaMarcaciones = db.listarMarcaciones(); // ADMIN VE TODO
            } else if (usuarioLogueado.getIdEmpleado() != null) {
                listaMarcaciones = db.listarMarcacionesPorEmpleado(usuarioLogueado.getIdEmpleado()); // USUARIO SOLO LAS SUYAS
            } else {
                listaMarcaciones = new ArrayList<>();
            }
        } else {
            listaMarcaciones = new ArrayList<>();
        }

        if (listaMarcaciones == null) {
            listaMarcaciones = new ArrayList<>();
        }
    }

    public void guardar() {
        nuevaMarcacion.setFechaHora(new Date());

        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.insertarMarcacion(nuevaMarcacion);

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Marcacion guardada"));
            nuevaMarcacion = new Marcacion();
            cargarMarcaciones();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo guardar"));
        }
    }

    public void editar() {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.actualizarMarcacion(marcacionSeleccionada);

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Marcacion actualizada"));
            marcacionSeleccionada = new Marcacion();
            cargarMarcaciones();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo actualizar"));
        }
    }

    public void eliminar(Marcacion m) {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.eliminarMarcacion(m.getIdMarcacion());

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Marcacion eliminada"));
            cargarMarcaciones();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo eliminar"));
        }
    }

    public void seleccionar(Marcacion m) {
        marcacionSeleccionada = m;
    }

    public void limpiar() {
        nuevaMarcacion = new Marcacion();
    }

    public Marcacion getNuevaMarcacion() {
        return nuevaMarcacion;
    }

    public void setNuevaMarcacion(Marcacion nuevaMarcacion) {
        this.nuevaMarcacion = nuevaMarcacion;
    }

    public Marcacion getMarcacionSeleccionada() {
        return marcacionSeleccionada;
    }

    public void setMarcacionSeleccionada(Marcacion marcacionSeleccionada) {
        this.marcacionSeleccionada = marcacionSeleccionada;
    }

    public List<Marcacion> getListaMarcaciones() {
        return listaMarcaciones;
    }

    public void setListaMarcaciones(List<Marcacion> listaMarcaciones) {
        this.listaMarcaciones = listaMarcaciones;
    }
}