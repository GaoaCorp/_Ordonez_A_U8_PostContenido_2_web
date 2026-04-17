package com.universidad.estudiantes.controller;

import com.universidad.estudiantes.model.Estudiante;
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

import java.util.Optional;

/**
 * Controlador MVC del CRUD de estudiantes.
 * <p>
 * Rutas bajo {@code /estudiantes}. Implementa el patron Post/Redirect/Get
 * en las operaciones de escritura y usa {@code @Valid} + {@link BindingResult}
 * para mostrar los errores de validacion sin perder los datos del formulario.
 * <p>
 * Nueva en Post-Contenido 2: la ruta {@code /estudiantes/ver/{id}} que
 * muestra los cursos en los que el estudiante esta inscrito (demuestra
 * la consulta inversa de la relacion bidireccional).
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService service;

    public EstudianteController(EstudianteService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("estudiantes", service.listarTodos());
        return "estudiantes/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("titulo", "Nuevo Estudiante");
        return "estudiantes/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("estudiante", service.buscarPorId(id));
        model.addAttribute("titulo", "Editar Estudiante");
        return "estudiantes/formulario";
    }

    /**
     * Vista de detalle que muestra los cursos en los que el estudiante
     * esta inscrito (consulta inversa de la relacion bidireccional).
     */
    @GetMapping("/ver/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        model.addAttribute("estudiante", service.buscarConCursos(id));
        return "estudiantes/detalle";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Estudiante estudiante,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {

        Optional<Estudiante> conMismoCorreo = service.buscarPorCorreo(estudiante.getCorreo());
        if (conMismoCorreo.isPresent()
                && !conMismoCorreo.get().getId().equals(estudiante.getId())) {
            result.rejectValue("correo", "duplicado",
                    "Ya existe un estudiante registrado con ese correo");
        }

        if (result.hasErrors()) {
            model.addAttribute("titulo", estudiante.getId() == null
                    ? "Nuevo Estudiante"
                    : "Editar Estudiante");
            return "estudiantes/formulario";
        }

        service.guardar(estudiante);
        flash.addFlashAttribute("mensaje",
                estudiante.getId() == null
                        ? "Estudiante creado correctamente"
                        : "Estudiante actualizado correctamente");
        return "redirect:/estudiantes";
    }

    @GetMapping("/eliminar/{id}")
    public String confirmarEliminar(@PathVariable Long id, Model model) {
        model.addAttribute("estudiante", service.buscarPorId(id));
        return "estudiantes/confirmar-eliminar";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        service.eliminar(id);
        flash.addFlashAttribute("mensaje", "Estudiante eliminado correctamente");
        return "redirect:/estudiantes";
    }
}
