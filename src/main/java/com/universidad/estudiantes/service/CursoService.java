package com.universidad.estudiantes.service;

import com.universidad.estudiantes.model.Curso;
import com.universidad.estudiantes.model.Estudiante;
import com.universidad.estudiantes.repository.CursoRepository;
import com.universidad.estudiantes.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Capa de servicio para gestionar {@link Curso} y la relacion de
 * inscripcion N:M con {@link Estudiante}.
 * <p>
 * Las lecturas se marcan {@code @Transactional(readOnly = true)} por
 * defecto. Las operaciones de inscripcion y desinscripcion llevan
 * {@code @Transactional} explicito porque mutan el estado de la relacion.
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Service
@Transactional(readOnly = true)
public class CursoService {

    private final CursoRepository cursoRepo;
    private final EstudianteRepository estudianteRepo;

    public CursoService(CursoRepository cursoRepo, EstudianteRepository estudianteRepo) {
        this.cursoRepo = cursoRepo;
        this.estudianteRepo = estudianteRepo;
    }

    /** Lista todos los cursos con sus estudiantes (JOIN FETCH, sin N+1). */
    public List<Curso> listarTodos() {
        return cursoRepo.findAllConEstudiantes();
    }

    /** Busca un curso con sus estudiantes por ID. */
    public Curso buscarPorId(Long id) {
        return cursoRepo.findByIdConEstudiantes(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado: " + id));
    }

    /** Guarda un curso nuevo o actualiza uno existente. */
    @Transactional
    public Curso guardar(Curso curso) {
        return cursoRepo.save(curso);
    }

    /** Elimina un curso por ID. La tabla de union tambien se limpia en cascada. */
    @Transactional
    public void eliminar(Long id) {
        Curso curso = buscarPorId(id);
        // Limpiamos la relacion manualmente para mantener la consistencia
        // bidireccional antes de borrar el curso.
        curso.getEstudiantes().forEach(e -> e.getCursos().remove(curso));
        curso.getEstudiantes().clear();
        cursoRepo.delete(curso);
    }

    /**
     * Inscribe un estudiante en un curso usando el helper method de la
     * entidad propietaria, garantizando la consistencia bidireccional.
     */
    @Transactional
    public void inscribirEstudiante(Long cursoId, Long estudianteId) {
        Curso curso = buscarPorId(cursoId);
        Estudiante estudiante = estudianteRepo.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado: " + estudianteId));
        curso.agregarEstudiante(estudiante);
        cursoRepo.save(curso);
    }

    /** Desinscribe un estudiante de un curso. */
    @Transactional
    public void desinscribirEstudiante(Long cursoId, Long estudianteId) {
        Curso curso = buscarPorId(cursoId);
        Estudiante estudiante = estudianteRepo.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado: " + estudianteId));
        curso.quitarEstudiante(estudiante);
        cursoRepo.save(curso);
    }
}
