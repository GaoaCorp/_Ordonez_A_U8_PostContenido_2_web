package com.universidad.estudiantes.repository;

import com.universidad.estudiantes.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de la entidad {@link Estudiante}.
 * <p>
 * Incluye consultas derivadas (Spring Data genera el SQL a partir del nombre
 * del metodo) y consultas JPQL personalizadas con {@code JOIN FETCH} para
 * evitar el problema N+1 cuando se accede a la coleccion de cursos.
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    /** Consulta derivada: busca por carrera (case-insensitive). */
    List<Estudiante> findByCarreraIgnoreCase(String carrera);

    /** Consulta derivada: busca por nombre o apellido (LIKE %texto%). */
    List<Estudiante> findByNombreContainingOrApellidoContaining(String nombre, String apellido);

    /** Usado para verificar la unicidad del correo antes de guardar. */
    Optional<Estudiante> findByCorreoIgnoreCase(String correo);

    /**
     * Carga un estudiante con sus cursos en una sola consulta SQL.
     * Util para mostrar en que cursos esta inscrito un estudiante
     * sin disparar consultas adicionales.
     */
    @Query("SELECT e FROM Estudiante e LEFT JOIN FETCH e.cursos WHERE e.id = :id")
    Optional<Estudiante> findByIdConCursos(@Param("id") Long id);
}
