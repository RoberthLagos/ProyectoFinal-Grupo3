package com.uth.grupo3.controller;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;

@Named
@SessionScoped
public class LoginController implements Serializable {

    private String usuario;
    private String password;

    public String login() {
        // Validación temporal para que puedas avanzar
        if ("admin".equals(usuario) && "123".equals(password)) {
            // Esto redirige a registro.xhtml
            return "registro?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Credenciales incorrectas"));
            return null;
        }
    }

    // Getters y Setters (Obligatorios para que JSF lea los campos)
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}