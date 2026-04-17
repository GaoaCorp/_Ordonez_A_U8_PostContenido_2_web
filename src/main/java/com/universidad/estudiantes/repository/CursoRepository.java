package com.universidad.estudiantes.repository;

import com.universidad.estudiantes.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de la entidad {@link Curso}.
 * <p>
 * Declara dos consultas JPQL personalizadas con {@code LEFT JOIN FETCH}
 * que cargan los estudiantes asociados en la misma sentencia SQL,
 * resolviendo el problema N+1 que ocurriria con {@code findAll()}
 * seguido del acceso a {@code curso.getEstudiantes()} para cada curso.
 * <p>
 * Se usa {@code DISTINCT} en {@code findAllConEstudiantes} para evitar
 * cursos duplicados en el resultado cuando un curso tiene varios
 * estudiantes (el JOIN multiplica las filas).
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    /**
     * Lista todos los cursos trayendo sus estudiantes en una sola consulta SQL.
     * Evita el problema N+1.
     */
    @Query("SELECT DISTINCT c FROM Curso c LEFT JOIN FETCH c.estudiantes")
    List<Curso> findAllConEstudiantes();

    /** Carga un curso especifico con sus estudiantes en una sola consulta. */
    @Query("SELECT c FROM Curso c LEFT JOIN FETCH c.estudiantes WHERE c.id = :id")
    Optional<Curso> findByIdConEstudiantes(@Param("id") Long id);
}
