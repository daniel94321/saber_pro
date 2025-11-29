package com.example.saberpro.controller.api;

import com.example.saberpro.config.StudentUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EstudianteController {

    @Autowired
    private JdbcTemplate jdbc;

    @GetMapping("/estudiante")
    public String cargarDashboard(Authentication auth, Model model) {

        if (auth == null || auth.getPrincipal() == null) {
            return "redirect:/login";
        }

        Object principal = auth.getPrincipal();

        if (principal instanceof StudentUserDetails s) {
            model.addAttribute("nombre",
                    (s.getNombreCompleto() == null || s.getNombreCompleto().isEmpty())
                            ? s.getUsername()
                            : s.getNombreCompleto());
            model.addAttribute("documento", s.getUsername());
            model.addAttribute("correo", s.getCorreo());
        } else {
            String username = auth.getName();
            model.addAttribute("nombre", username);
            model.addAttribute("documento", username);
            model.addAttribute("correo", "");
        }

        return "estudiante";
    }

    // ============================================
    // RESULTADOS DEL ESTUDIANTE
    // ============================================
    @GetMapping("/estudiante/resultados")
    public String verResultados(Authentication auth, Model model) {

        if (auth == null) {
            return "redirect:/login";
        }

        String documento = auth.getName();

        String sql = """
            SELECT
                CONCAT(e.primer_nombre, ' ', e.segundo_nombre, ' ',
                       e.primer_apellido, ' ', e.segundo_apellido)
                       AS nombre_completo,

                e.numero_documento,
                e.numero_registro,
                e.puntaje,
                e.saber_pro_puntaje_nivel,
                e.comunicacion_escrita,
                e.comunicacion_escrita_nivel,
                e.razonamiento_cuantitativo,
                e.razonamiento_cuantitativo_nivel,
                e.lectura_critica,
                e.lectura_critica_nivel,
                e.competencias_ciudadanas,
                e.competencias_ciudadanas_nivel,
                e.ingles,
                e.ingles_nivel,
                e.formulacion_proyectos_ingenieria,
                e.formulacion_proyectos_ingenieria_nivel,
                e.pensamiento_cientifico_matematicas_estadistica,
                e.pensamiento_cientifico_matematicas_estadistica_nivel,
                e.diseno_software,
                e.diseno_software_nivel,
                e.nivel_ingles
            FROM estudiantes e
            WHERE e.numero_documento = ?
            LIMIT 1
        """;

        try {
            var result = jdbc.queryForMap(sql, documento);
            model.addAttribute("documento", documento);
            result.forEach(model::addAttribute);

            // ============================
            // CALCULAR BENEFICIO AQUÍ
            // ============================
            int puntajeNum = 0;

            if (result.get("puntaje") != null) {
                String p = result.get("puntaje").toString().trim();
                if (p.matches("^[0-9]+$")) {
                    puntajeNum = Integer.parseInt(p);
                }
            }

            String beneficio;

            if (puntajeNum < 80) beneficio = "NO PUEDE GRADUARSE";
            else if (puntajeNum < 120) beneficio = "Sin beneficios";
            else if (puntajeNum <= 150) beneficio = "Exoneración + Nota 4.5";
            else if (puntajeNum <= 170) beneficio = "Exoneración + Nota 4.7 + 50% Derechos";
            else beneficio = "Exoneración + Nota 5.0 + 100% Derechos";

            model.addAttribute("beneficio", beneficio);

        } catch (Exception e) {
            model.addAttribute("error", "No se encontraron resultados para este estudiante.");
        }

        return "resultados";
    }
}
