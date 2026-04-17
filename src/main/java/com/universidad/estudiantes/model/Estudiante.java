package com.universidad.estudiantes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.Set;

/**
 * Entidad JPA que representa un Estudiante.
 * <p>
 * En esta version (Unidad 8 - Post 2) se ha anadido el <b>lado inverso</b>
 * de la relacion N:M con {@link Curso} mediante el atributo {@code cursos}
 * y la anotacion {@code @ManyToMany(mappedBy = "estudiantes")}. El valor
 * "estudiantes" indica el nombre del campo en la entidad Curso que declara
 * la tabla de union ({@code @JoinTable}). Al ser el lado inverso:
 * <ul>
 *   <li>No puede declarar {@code @JoinTable}.</li>
 *   <li>Las modificaciones de la coleccion no se persisten por si solas;
 *       se hacen a traves de los helper methods de {@link Curso}.</li>
 * </ul>
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido debe tener entre 2 y 100 caracteres")
    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo debe ser una direccion valida")
    @Column(name = "correo", nullable = false, unique = true, length = 150)
    private String correo;

    @NotBlank(message = "La carrera es obligatoria")
    @Size(min = 2, max = 100, message = "La carrera debe tener entre 2 y 100 caracteres")
    @Column(name = "carrera", nullable = false, length = 100)
    private String carrera;

    /**
     * Lado inverso de la relacion N:M con Curso.
     * <p>
     * {@code mappedBy = "estudiantes"} indica que la tabla de union es
     * controlada por el campo {@code estudiantes} de la entidad Curso.
     */
    @ManyToMany(mappedBy = "estudiantes", fetch = FetchType.LAZY)
    private Set<Curso> cursos = new HashSet<>();

    public Estudiante() {
    }

    public Estudiante(String nombre, String apellido, String correo, String carrera) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.carrera = carrera;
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public Set<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(Set<Curso> cursos) {
        this.cursos = cursos;
    }

    @Override
    public String toString() {
        return "Estudiante{id=" + id + ", nombre='" + nombre + "', apellido='" + apellido
                + "', correo='" + correo + "', carrera='" + carrera + "'}";
    }
}
