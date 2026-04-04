package com.control.controller;

import com.control.model.Empleado;
import com.control.model.Marcacion;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class MarcacionController implements Serializable {

    private Marcacion nuevaMarcacion = new Marcacion();
    private List<Marcacion> listaMarcaciones = new ArrayList<>();

    public MarcacionController() {
        nuevaMarcacion.setEmpleado(new Empleado());
    }

    public void registrarMarcacion(String tipo) {
        Marcacion registro = new Marcacion();
        registro.setIdMarcacion(listaMarcaciones.size() + 1);
        registro.setFechaHora(LocalDateTime.now());
        registro.setTipo(tipo);
        registro.setObservacion(nuevaMarcacion.getObservacion());
        registro.setEmpleado(nuevaMarcacion.getEmpleado());

        if (nuevaMarcacion.getEmpleado() != null) {
            registro.setIdEmpleado(nuevaMarcacion.getEmpleado().getId());
        }

        listaMarcaciones.add(registro);

        nuevaMarcacion = new Marcacion();
        nuevaMarcacion.setEmpleado(new Empleado());
    }

    public void eliminarMarcacion(Marcacion marcacion) {
        listaMarcaciones.remove(marcacion);
    }

    public Marcacion getNuevaMarcacion() {
        return nuevaMarcacion;
    }

    public void setNuevaMarcacion(Marcacion nuevaMarcacion) {
        this.nuevaMarcacion = nuevaMarcacion;
    }

    public List<Marcacion> getListaMarcaciones() {
        return listaMarcaciones;
    }

    public void setListaMarcaciones(List<Marcacion> listaMarcaciones) {
        this.listaMarcaciones = listaMarcaciones;
    }
}