package com.example.saberpro.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private JdbcTemplate jdbc;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        System.out.println("🟡 Buscando usuario: " + username);

        // ==================================================
        // 1) Login de COORDINACIÓN
        // ==================================================
        try {
            return jdbc.queryForObject(
                """
                SELECT u.username, u.password, r.nombre AS rol
                FROM usuarios u
                INNER JOIN roles r ON u.rol_id = r.id
                WHERE u.username = ?
                """,
                (rs, rowNum) -> {

                    return User.withUsername(rs.getString("username"))
                            .password(rs.getString("password"))
                            .roles("COORDINACION")  // Siempre ROLE_COORDINACION
                            .build();
                },
                username
            );

        } catch (Exception e) {
            System.out.println("🔴 No encontrado en usuarios.");
        }

        // ==================================================
        // 2) Login de ESTUDIANTE (numero_documento + telefono)
        // ==================================================
        try {
            return jdbc.queryForObject(
                """
                SELECT numero_documento, numero_telefonico, primer_nombre, primer_apellido, correo_electronico
                FROM estudiantes
                WHERE numero_documento = ?
                """,
                (rs, rowNum) -> {
                    String documento = rs.getString("numero_documento");
                    String telefono = rs.getString("numero_telefonico");
                    // Construir un nombre completo con las columnas disponibles:
                    String nombre1 = "";
                    String apellido1 = "";
                    try { nombre1 = rs.getString("primer_nombre"); } catch (Exception ex) {}
                    try { apellido1 = rs.getString("primer_apellido"); } catch (Exception ex) {}
                    String nombreCompleto = ( (nombre1 != null ? nombre1 : "") + " " + (apellido1 != null ? apellido1 : "") ).trim();
                    String correo = rs.getString("correo_electronico");

                    // Crear StudentUserDetails usando una autoridad ROLE_ESTUDIANTE
                    java.util.List<org.springframework.security.core.authority.SimpleGrantedAuthority> auths =
                            java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_ESTUDIANTE"));

                    return new StudentUserDetails(
                            documento,
                            telefono,
                            auths,
                            nombreCompleto,
                            correo
                    );
                },
                username
            );

        } catch (Exception e) {
            System.out.println("🔴 No encontrado en estudiantes.");
        }
        throw new UsernameNotFoundException("Usuario no encontrado");
    }
}
