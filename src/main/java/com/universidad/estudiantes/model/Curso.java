package com.universidad.estudiantes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.Set;

/**
 * Entidad JPA que representa un Curso academico.
 * <p>
 * Un curso puede tener muchos estudiantes inscritos y, simetricamente,
 * un estudiante puede estar inscrito en muchos cursos. Esta cardinalidad
 * N:M se modela con {@code @ManyToMany}. En esta entidad se define el
 * <b>lado propietario</b> de la relacion: aqui se declara la tabla de
 * union con {@code @JoinTable}.
 * <p>
 * La entidad {@link Estudiante} declara el <b>lado inverso</b>
 * ({@code mappedBy = "estudiantes"}), por lo que las modificaciones
 * de la relacion siempre deben hacerse a traves de los helper methods
 * {@link #agregarEstudiante(Estudiante)} y {@link #quitarEstudiante(Estudiante)}
 * para mantener ambos lados sincronizados.
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del curso es obligatorio")
    @Size(min = 2, max = 150, message = "El nombre debe tener entre 2 y 150 caracteres")
    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Min(value = 0, message = "Los creditos no pueden ser negativos")
    @Column(name = "creditos", nullable = false)
    private int creditos;

    /**
     * Lado propietario de la relacion N:M con Estudiante.
     * <p>
     * Se usa {@code FetchType.LAZY} (por defecto en @ManyToMany) para evitar
     * cargar automaticamente la coleccion en cada consulta. Para las pantallas
     * que necesitan los estudiantes se usa una consulta explicita con
     * {@code JOIN FETCH} en el repositorio, evitando el problema N+1.
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "curso_estudiante",
            joinColumns = @JoinColumn(name = "curso_id"),
            inverseJoinColumns = @JoinColumn(name = "estudiante_id")
    )
    private Set<Estudiante> estudiantes = new HashSet<>();

    /** Constructor vacio requerido por JPA. */
    public Curso() {
    }

    public Curso(String nombre, int creditos) {
        this.nombre = nombre;
        this.creditos = creditos;
    }

    // ================= Helper methods =================
    // Mantienen la relacion bidireccional consistente en memoria.
    // Sin estos metodos, al inscribir o desinscribir la coleccion del
    // otro lado quedaria desactualizada hasta que Hibernate recargue
    // la entidad.

    public void agregarEstudiante(Estudiante e) {
        this.estudiantes.add(e);
        e.getCursos().add(this);
    }

    public void quitarEstudiante(Estudiante e) {
        this.estudiantes.remove(e);
        e.getCursos().remove(this);
    }

    // ================= Getters y Setters =================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public Set<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(Set<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    @Override
    public String toString() {
        return "Curso{id=" + id + ", nombre='" + nombre + "', creditos=" + creditos + '}';
    }
}
