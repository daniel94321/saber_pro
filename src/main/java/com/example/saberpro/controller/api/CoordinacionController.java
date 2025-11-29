package com.example.saberpro.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class CoordinacionController {

    @Autowired
    private JdbcTemplate jdbc;

    // ============================================
    // DASHBOARD PRINCIPAL
    // ============================================
    @GetMapping("/coordinacion")
    public String panelCoordinacion(Model model) {

        Integer total = jdbc.queryForObject("SELECT COUNT(*) FROM estudiantes", Integer.class);

        Double promedio = jdbc.queryForObject("""
                SELECT AVG(
                    CASE 
                        WHEN puntaje REGEXP '^[0-9]+$' 
                        THEN CAST(puntaje AS UNSIGNED) 
                        ELSE 0 
                    END
                ) FROM estudiantes
        """, Double.class);

        model.addAttribute("total", total);
        model.addAttribute("promedio", promedio != null ? String.format("%.2f", promedio) : "0");

        return "coordinacion";
    }

    // ============================================
    // CRUD - MOSTRAR TODOS LOS ESTUDIANTES
    // ============================================
    @GetMapping("/coordinacion/actualizar-datos")
    public String crudEstudiantes(
            @RequestParam(value = "ordenar", required = false, defaultValue = "id") String ordenar,
            Model model) {

        // total estudiantes
        Integer total = jdbc.queryForObject("SELECT COUNT(*) FROM estudiantes", Integer.class);
        model.addAttribute("total", total);

        // consulta ordenada
        String sql = "SELECT * FROM estudiantes ORDER BY " + ordenar;
        List<Map<String, Object>> lista = jdbc.queryForList(sql);

        model.addAttribute("estudiantes", lista);

        return "crud_estudiantes";
    }

    // =====================================================
    // FORMULARIO EDITAR
    // =====================================================
    @GetMapping("/coordinacion/estudiantes/editar/{id}")
    public String editarEstudiante(@PathVariable("id") int id, Model model) {

        String sql = "SELECT * FROM estudiantes WHERE id = ?";
        Map<String, Object> estudiante = jdbc.queryForMap(sql, id);

        model.addAttribute("estudiante", estudiante);

        return "editar_estudiante"; // ← esta vista la crearemos
    }

    // =====================================================
    // ACTUALIZAR ESTUDIANTE
    // =====================================================
    @PostMapping("/coordinacion/estudiantes/actualizar")
    public String actualizarEstudiante(
            @RequestParam Map<String, String> params) {

        String sql = """
                UPDATE estudiantes SET
                    numero_documento = ?,
                    primer_nombre = ?,
                    segundo_nombre = ?,
                    primer_apellido = ?,
                    segundo_apellido = ?,
                    correo_electronico = ?,
                    numero_telefonico = ?,
                    puntaje = ?,
                    saber_pro_puntaje_nivel = ?,
                    numero_registro = ?
                WHERE id = ?
                """;

        jdbc.update(sql,
                params.get("numero_documento"),
                params.get("primer_nombre"),
                params.get("segundo_nombre"),
                params.get("primer_apellido"),
                params.get("segundo_apellido"),
                params.get("correo_electronico"),
                params.get("numero_telefonico"),
                params.get("puntaje"),
                params.get("saber_pro_puntaje_nivel"),
                params.get("numero_registro"),
                params.get("id")
        );

        return "redirect:/coordinacion/actualizar-datos?success";
    }

    // =====================================================
    // ELIMINAR ESTUDIANTE
    // =====================================================
    @GetMapping("/coordinacion/estudiantes/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable("id") int id) {

        jdbc.update("DELETE FROM estudiantes WHERE id = ?", id);

        return "redirect:/coordinacion/actualizar-datos?eliminado";
    }

    // ============================================
    // INFORME DETALLADO
    // ============================================
    @GetMapping("/coordinacion/informe-detallado")
    public String informeDetallado(Model model) {

        String sql = "SELECT * FROM estudiantes ORDER BY id ASC";
        model.addAttribute("estudiantes", jdbc.queryForList(sql));

        return "informe_detallado";
    }

    // ============================================
    // INFORME BENEFICIOS
    // ============================================
    @GetMapping("/coordinacion/beneficios")
    public String beneficios(Model model) {

        String sql = """
            SELECT *,
                CASE 
                    WHEN puntaje REGEXP '^[0-9]+$' 
                    THEN CAST(puntaje AS UNSIGNED) 
                    ELSE 0
                END AS puntaje_num
            FROM estudiantes
            ORDER BY puntaje_num DESC
        """;

        List<Map<String, Object>> lista = jdbc.queryForList(sql);

        for (Map<String, Object> e : lista) {
            int p = Integer.parseInt(e.get("puntaje_num").toString());
            String beneficio;

            if (p < 80) beneficio = "NO PUEDE GRADUARSE";
            else if (p < 120) beneficio = "Sin beneficios";
            else if (p <= 150) beneficio = "Exoneración + Nota 4.5";
            else if (p <= 170) beneficio = "Exoneración + Nota 4.7 + 50% Derechos";
            else beneficio = "Exoneración + Nota 5.0 + 100% Derechos";

            e.put("beneficio", beneficio);
        }

        model.addAttribute("estudiantes", lista);

        return "informe_beneficios";
    }
    
 // ============================================
 // EDITAR ESTUDIANTE (GET)
 // ============================================
 @GetMapping("/coordinacion/editar/{id}")
 public String editarEstudiante1(@PathVariable int id, Model model) {

     String sql = "SELECT * FROM estudiantes WHERE id = ?";
     Map<String, Object> est = jdbc.queryForMap(sql, id);

     model.addAttribute("estudiante", est);
     return "editar_estudiante";
 }

 // ============================================
 // EDITAR ESTUDIANTE (POST)
 // ============================================
 @PostMapping("/coordinacion/editar/{id}")
 public String actualizarEstudiante(
         @PathVariable int id,
         @RequestParam Map<String, Object> datos) {

     String sql = """
             UPDATE estudiantes SET 
                 numero_documento = ?, 
                 correo_electronico = ?, 
                 numero_telefonico = ?, 
                 primer_nombre = ?, 
                 segundo_nombre = ?, 
                 primer_apellido = ?, 
                 segundo_apellido = ?, 
                 puntaje = ?, 
                 saber_pro_puntaje_nivel = ?, 
                 numero_registro = ?
             WHERE id = ?
         """;

     jdbc.update(sql,
             datos.get("numero_documento"),
             datos.get("correo_electronico"),
             datos.get("numero_telefonico"),
             datos.get("primer_nombre"),
             datos.get("segundo_nombre"),
             datos.get("primer_apellido"),
             datos.get("segundo_apellido"),
             datos.get("puntaje"),
             datos.get("saber_pro_puntaje_nivel"),
             datos.get("numero_registro"),
             id
     );

     return "redirect:/coordinacion/actualizar-datos";
 }

 // ============================================
 // ELIMINAR ESTUDIANTE
 // ============================================
 @GetMapping("/coordinacion/eliminar/{id}")
 public String eliminarEstudiante1(@PathVariable int id) {

     jdbc.update("DELETE FROM estudiantes WHERE id = ?", id);

     return "redirect:/coordinacion/actualizar-datos";
 }
    
}
