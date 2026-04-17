package com.universidad.estudiantes.service;

import com.universidad.estudiantes.model.Estudiante;
import com.universidad.estudiantes.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Capa de servicio del CRUD de estudiantes.
 * <p>
 * Las operaciones de lectura se anotan con
 * {@code @Transactional(readOnly = true)} para que Hibernate no marque
 * la sesion como "dirty" y pueda optimizar el flush. Las escrituras
 * llevan {@code @Transactional} normal.
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Service
@Transactional(readOnly = true)
public class EstudianteService {

    private final EstudianteRepository repo;

    public EstudianteService(EstudianteRepository repo) {
        this.repo = repo;
    }

    public List<Estudiante> listarTodos() {
        return repo.findAll();
    }

    public Estudiante buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado: " + id));
    }

    /**
     * Busca un estudiante incluyendo la coleccion de cursos en la misma
     * consulta SQL (JOIN FETCH), evitando consultas adicionales al
     * acceder a {@code getCursos()} en la vista.
     */
    public Estudiante buscarConCursos(Long id) {
        return repo.findByIdConCursos(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado: " + id));
    }

    public Optional<Estudiante> buscarPorCorreo(String correo) {
        return repo.findByCorreoIgnoreCase(correo);
    }

    @Transactional
    public Estudiante guardar(Estudiante estudiante) {
        return repo.save(estudiante);
    }

    @Transactional
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
