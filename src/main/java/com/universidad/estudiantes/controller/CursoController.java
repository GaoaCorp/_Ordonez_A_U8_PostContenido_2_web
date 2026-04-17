package com.universidad.estudiantes.controller;

import com.universidad.estudiantes.model.Curso;
import com.universidad.estudiantes.service.CursoService;
import com.universidad.estudiantes.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador MVC para gestion de cursos e inscripciones.
 * <p>
 * Expone rutas bajo {@code /cursos}:
 * <ul>
 *   <li>{@code GET /cursos} - listado de cursos con sus estudiantes.</li>
 *   <li>{@code GET /cursos/nuevo} - formulario de creacion.</li>
 *   <li>{@code POST /cursos/guardar} - persiste (crea o actualiza).</li>
 *   <li>{@code GET /cursos/{id}/inscribir} - pantalla para inscribir estudiantes.</li>
 *   <li>{@code POST /cursos/{cursoId}/inscribir/{estudianteId}} - inscribe.</li>
 *   <li>{@code POST /cursos/{cursoId}/desinscribir/{estudianteId}} - desinscribe.</li>
 *   <li>{@code POST /cursos/eliminar/{id}} - elimina el curso.</li>
 * </ul>
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Controller
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;
    private final EstudianteService estudianteService;

    public CursoController(CursoService cursoService, EstudianteService estudianteService) {
        this.cursoService = cursoService;
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cursos", cursoService.listarTodos());
        return "cursos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarNuevo(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("titulo", "Nuevo Curso");
        return "cursos/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarEditar(@PathVariable Long id, Model model) {
        model.addAttribute("curso", cursoService.buscarPorId(id));
        model.addAttribute("titulo", "Editar Curso");
        return "cursos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Curso curso,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("titulo", curso.getId() == null ? "Nuevo Curso" : "Editar Curso");
            return "cursos/formulario";
        }
        cursoService.guardar(curso);
        flash.addFlashAttribute("mensaje",
                curso.getId() == null
                        ? "Curso creado correctamente"
                        : "Curso actualizado correctamente");
        return "redirect:/cursos";
    }

    @GetMapping("/{id}/inscribir")
    public String mostrarInscripcion(@PathVariable Long id, Model model) {
        Curso curso = cursoService.buscarPorId(id);
        model.addAttribute("curso", curso);
        // Mostramos todos los estudiantes para que el usuario elija.
        // La vista marca los que ya estan inscritos.
        model.addAttribute("estudiantes", estudianteService.listarTodos());
        return "cursos/inscribir";
    }

    @PostMapping("/{cursoId}/inscribir/{estudianteId}")
    public String inscribir(@PathVariable Long cursoId,
                            @PathVariable Long estudianteId,
                            RedirectAttributes flash) {
        cursoService.inscribirEstudiante(cursoId, estudianteId);
        flash.addFlashAttribute("mensaje", "Estudiante inscrito correctamente");
        return "redirect:/cursos/" + cursoId + "/inscribir";
    }

    @PostMapping("/{cursoId}/desinscribir/{estudianteId}")
    public String desinscribir(@PathVariable Long cursoId,
                               @PathVariable Long estudianteId,
                               RedirectAttributes flash) {
        cursoService.desinscribirEstudiante(cursoId, estudianteId);
        flash.addFlashAttribute("mensaje", "Estudiante desinscrito correctamente");
        return "redirect:/cursos/" + cursoId + "/inscribir";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        cursoService.eliminar(id);
        flash.addFlashAttribute("mensaje", "Curso eliminado correctamente");
        return "redirect:/cursos";
    }
}
