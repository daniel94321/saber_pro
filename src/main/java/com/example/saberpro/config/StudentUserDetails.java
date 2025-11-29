package com.example.saberpro.config;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class StudentUserDetails extends User {

    private final String nombreCompleto;
    private final String correo;

    public StudentUserDetails(String username, String password,
                              Collection<? extends GrantedAuthority> authorities,
                              String nombreCompleto, String correo) {
        super(username, password, authorities);
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }
}
