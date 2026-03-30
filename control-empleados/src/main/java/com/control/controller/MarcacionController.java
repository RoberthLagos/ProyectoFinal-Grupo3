package com.control.controller;

import com.control.model.Empleado;
import com.control.model.Marcacion;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Named // Esto permite que la página .xhtml reconozca este código
@SessionScoped // Mantiene los datos mientras el navegador esté abierto
public class MarcacionController implements Serializable {

    private Marcacion nuevaMarcacion = new Marcacion();
    private List<Marcacion> listaMarcaciones = new ArrayList<>();

    public MarcacionController() {
        // Por ahora, inicializamos un empleado vacío dentro de la marcación
        nuevaMarcacion.setEmpleado(new Empleado());
    }

    // El método que se activará al hacer clic en el botón
    public void registrarMarcacion(String tipo) {
        nuevaMarcacion.setFechaHora(LocalDateTime.now());
        nuevaMarcacion.setTipo(tipo);

        // Guardamos la marcación en nuestra lista temporal
        listaMarcaciones.add(nuevaMarcacion);

        // Limpiamos para la siguiente marcación
        nuevaMarcacion = new Marcacion();
        nuevaMarcacion.setEmpleado(new Empleado());

        System.out.println("¡Marcación de " + tipo + " registrada con éxito!");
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