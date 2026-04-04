package com.control.controller;
import com.control.BaseDeDatos.BaseDeDatos;
import com.control.model.Usuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serializable;

@Named
@SessionScoped
public class LoginController implements Serializable {

    private String username;
    private String password;
    private Usuario usuarioLogueado;

    public String login() {
        BaseDeDatos db = new BaseDeDatos();
        Usuario u = db.validarLogin(username, password);

        if (u != null) {
            usuarioLogueado = u;

            FacesContext.getCurrentInstance().getExternalContext()
                    .getSessionMap().put("usuarioLogueado", usuarioLogueado);

            return "index.xhtml?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "Usuario o contraseña incorrectos"));
            return null;
        }
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        usuarioLogueado = null;
        username = null;
        password = null;
        return "login.xhtml?faces-redirect=true";
    }

    public void verificarSesion() {
        try {
            if (usuarioLogueado == null) {
                FacesContext.getCurrentInstance().getExternalContext()
                        .redirect("login.xhtml");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean isAdmin() {
        return usuarioLogueado != null
                && usuarioLogueado.getRol() != null
                && usuarioLogueado.getRol().equalsIgnoreCase("ADMIN");
    }

    public String getNombreUsuario() {
        if (usuarioLogueado != null) {
            return usuarioLogueado.getUsername();
        }
        return "";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Usuario getUsuarioLogueado() {
        return usuarioLogueado;
    }

    public void setUsuarioLogueado(Usuario usuarioLogueado) {
        this.usuarioLogueado = usuarioLogueado;
    }
}