package com.control.controller;

import com.control.BaseDeDatos.BaseDeDatos;
import com.control.model.Puesto;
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
public class PuestoController implements Serializable {

    private Puesto nuevoPuesto;
    private Puesto puestoSeleccionado;
    private List<Puesto> listaPuestos;

    @PostConstruct
    public void init() {
        nuevoPuesto = new Puesto();
        puestoSeleccionado = new Puesto();
        listaPuestos = new ArrayList<>();
        cargarPuestos();
    }

    public void cargarPuestos() {
        BaseDeDatos db = new BaseDeDatos();
        listaPuestos = db.listarPuestos();

        if (listaPuestos == null) {
            listaPuestos = new ArrayList<>();
        }
    }

    public void guardar() {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.insertarPuesto(nuevoPuesto);

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Puesto guardado"));
            nuevoPuesto = new Puesto();
            cargarPuestos();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo guardar"));
        }
    }

    public void editar() {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.actualizarPuesto(puestoSeleccionado);

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Puesto actualizado"));
            puestoSeleccionado = new Puesto();
            cargarPuestos();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo actualizar"));
        }
    }

    public void eliminar(Puesto p) {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.eliminarPuesto(p.getIdPuesto());

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Puesto eliminado"));
            cargarPuestos();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo eliminar"));
        }
    }

    public void seleccionar(Puesto p) {
        puestoSeleccionado = p;
    }

    public void limpiar() {
        nuevoPuesto = new Puesto();
    }

    public Puesto getNuevoPuesto() {
        return nuevoPuesto;
    }

    public void setNuevoPuesto(Puesto nuevoPuesto) {
        this.nuevoPuesto = nuevoPuesto;
    }

    public Puesto getPuestoSeleccionado() {
        return puestoSeleccionado;
    }

    public void setPuestoSeleccionado(Puesto puestoSeleccionado) {
        this.puestoSeleccionado = puestoSeleccionado;
    }

    public List<Puesto> getListaPuestos() {
        return listaPuestos;
    }

    public void setListaPuestos(List<Puesto> listaPuestos) {
        this.listaPuestos = listaPuestos;
    }
}