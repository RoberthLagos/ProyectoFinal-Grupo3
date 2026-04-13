package com.control.controller;

import com.control.BaseDeDatos.BaseDeDatos;
import com.control.model.Empleado;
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
public class EmpleadoController implements Serializable {

    private Empleado nuevoEmpleado;
    private Empleado empleadoSeleccionado;
    private List<Empleado> listaEmpleados;

    @PostConstruct
    public void init() {
        nuevoEmpleado = new Empleado();
        empleadoSeleccionado = new Empleado();
        listaEmpleados = new ArrayList<>();
        cargarEmpleados();
    }

    public void cargarEmpleados() {
        BaseDeDatos db = new BaseDeDatos();
        listaEmpleados = db.listarEmpleados();

        if (listaEmpleados == null) {
            listaEmpleados = new ArrayList<>();
        }
    }

    public void guardar() {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.insertarEmpleado(nuevoEmpleado);

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Empleado guardado"));
            nuevoEmpleado = new Empleado();
            cargarEmpleados();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo guardar"));
        }
    }

    public void editar() {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.actualizarEmpleado(empleadoSeleccionado);

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Empleado actualizado"));
            empleadoSeleccionado = new Empleado();
            cargarEmpleados();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo actualizar"));
        }
    }

    public void eliminar(Empleado e) {
        BaseDeDatos db = new BaseDeDatos();
        boolean ok = db.eliminarEmpleado(e.getIdEmpleado());

        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Empleado eliminado"));
            cargarEmpleados();
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "No se pudo eliminar"));
        }
    }

    public void seleccionar(Empleado e) {
        empleadoSeleccionado = e;
    }

    public void limpiar() {
        nuevoEmpleado = new Empleado();
    }

    public Empleado getNuevoEmpleado() {
        return nuevoEmpleado;
    }

    public void setNuevoEmpleado(Empleado nuevoEmpleado) {
        this.nuevoEmpleado = nuevoEmpleado;
    }

    public Empleado getEmpleadoSeleccionado() {
        return empleadoSeleccionado;
    }

    public void setEmpleadoSeleccionado(Empleado empleadoSeleccionado) {
        this.empleadoSeleccionado = empleadoSeleccionado;
    }

    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void setListaEmpleados(List<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }
}