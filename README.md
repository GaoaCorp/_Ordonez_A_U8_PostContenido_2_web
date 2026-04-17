# Estudiantes y Cursos — Relación @ManyToMany con JPA/Hibernate

**Autor:** Gustavo Adolfo Ordoñez Aguilar
**Asignatura:** Programación Web — Unidad 8: Persistencia con JPA/Hibernate (Post-Contenido 2)
**Institución:** Universidad de Santander (UDES) — Ingeniería de Sistemas
**Año:** 2026

---

## 📋 Descripción

Extensión del proyecto del [Post-Contenido 1](https://github.com/GaoaCorp/Ordonez_AU8_PostContenido_1_web) que **agrega la entidad `Curso`** y modela la relación **N:M bidireccional** entre `Curso` y `Estudiante` usando JPA/Hibernate. Cubre:

- Relación `@ManyToMany` con `@JoinTable` personalizado en el lado propietario (`Curso`).
- Lado inverso con `mappedBy` en `Estudiante`.
- **Helper methods** (`agregarEstudiante` / `quitarEstudiante`) para mantener la relación bidireccional sincronizada en memoria.
- **`JOIN FETCH`** en consultas JPQL para evitar el problema **N+1** al listar cursos con sus estudiantes y estudiantes con sus cursos.
- Uso de `DISTINCT` en JPQL para eliminar duplicados cuando el JOIN multiplica filas.
- UI funcional para inscribir / desinscribir estudiantes en cursos.
- Vista de detalle de un estudiante que muestra sus cursos inscritos (consulta inversa).

## 🗂 Diagrama entidad-relación

```
┌─────────────────────────┐         ┌──────────────────────┐         ┌───────────────────────┐
│      estudiantes        │         │  curso_estudiante    │         │       cursos          │
├─────────────────────────┤         ├──────────────────────┤         ├───────────────────────┤
│  id        BIGINT  PK   │◄────────┤  estudiante_id  FK   │         │  id       BIGINT  PK  │
│  nombre    VARCHAR(100) │         │  curso_id       FK   ├────────►│  nombre   VARCHAR(150)│
│  apellido  VARCHAR(100) │         └──────────────────────┘         │  creditos INT         │
│  correo    VARCHAR(150) │                  │                       └───────────────────────┘
│            UNIQUE       │                  │
│  carrera   VARCHAR(100) │                  │
└─────────────────────────┘                  │
                                             │
                              Tabla de union creada automaticamente
                              por Hibernate gracias a @JoinTable.
                              Contiene la PK compuesta (curso_id, estudiante_id).
```

Cardinalidad **N:M**: un estudiante puede inscribirse en varios cursos y un curso puede tener varios estudiantes inscritos.

## 🛠 Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.5 |
| Spring Data JPA | incluido |
| Hibernate ORM | 6.4.x (incluido) |
| Thymeleaf | incluido |
| Bean Validation | incluido |
| MySQL Connector/J | incluido |
| H2 (perfil `dev`) | incluido |
| Maven | 3.8+ |

## 📁 Estructura del proyecto

```
estudiantes-cursos/
├── pom.xml
├── README.md
├── .gitignore
├── db/init.sql
├── docs/capturas/                            ← screenshots
└── src/
    ├── main/
    │   ├── java/com/universidad/estudiantes/
    │   │   ├── EstudiantesApplication.java
    │   │   ├── model/
    │   │   │   ├── Estudiante.java           ← lado inverso (@ManyToMany mappedBy)
    │   │   │   └── Curso.java                ← lado propietario (@JoinTable)
    │   │   ├── repository/
    │   │   │   ├── EstudianteRepository.java ← findByIdConCursos (JOIN FETCH)
    │   │   │   └── CursoRepository.java      ← findAllConEstudiantes (JOIN FETCH)
    │   │   ├── service/
    │   │   │   ├── EstudianteService.java
    │   │   │   └── CursoService.java         ← inscribir / desinscribir
    │   │   └── controller/
    │   │       ├── EstudianteController.java ← nueva ruta /ver/{id}
    │   │       ├── CursoController.java      ← CRUD + inscripciones
    │   │       └── HomeController.java
    │   └── resources/
    │       ├── application.properties        ← MySQL por defecto
    │       ├── application-dev.properties    ← perfil H2 opcional
    │       └── templates/
    │           ├── estudiantes/
    │           │   ├── lista.html            ← con boton "Ver cursos"
    │           │   ├── formulario.html
    │           │   ├── confirmar-eliminar.html
    │           │   └── detalle.html          ← NUEVA: cursos inscritos del estudiante
    │           └── cursos/
    │               ├── lista.html            ← NUEVA
    │               ├── formulario.html       ← NUEVA
    │               └── inscribir.html        ← NUEVA: 2 columnas (inscritos / disponibles)
    └── test/java/.../EstudiantesApplicationTests.java
```

## 🚀 Cómo ejecutar

### Opción A — Con MySQL

```bash
mysql -u root -p < db/init.sql
mvn spring-boot:run
```

### Opción B — Sin MySQL (H2 en memoria)

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Abre en el navegador:

- `http://localhost:8080/estudiantes` — gestión de estudiantes (con botón "Ver cursos")
- `http://localhost:8080/cursos` — gestión de cursos con inscripciones

## 🔄 Rutas disponibles

**Estudiantes (heredadas del Post 1 + nueva vista de detalle):**

| Método | Ruta | Acción |
|---|---|---|
| GET | `/estudiantes` | Listar |
| GET | `/estudiantes/nuevo` | Crear |
| GET | `/estudiantes/editar/{id}` | Editar |
| GET | `/estudiantes/ver/{id}` | **Detalle con cursos inscritos** (nuevo) |
| POST | `/estudiantes/guardar` | Persistir |
| POST | `/estudiantes/eliminar/{id}` | Eliminar |

**Cursos (nuevos):**

| Método | Ruta | Acción |
|---|---|---|
| GET | `/cursos` | Listar con estudiantes (`JOIN FETCH`) |
| GET | `/cursos/nuevo` | Crear curso |
| GET | `/cursos/editar/{id}` | Editar curso |
| POST | `/cursos/guardar` | Persistir |
| GET | `/cursos/{id}/inscribir` | Pantalla de inscripción |
| POST | `/cursos/{cursoId}/inscribir/{estudianteId}` | Inscribir |
| POST | `/cursos/{cursoId}/desinscribir/{estudianteId}` | Desinscribir |
| POST | `/cursos/eliminar/{id}` | Eliminar |

## 🧩 Cómo se resuelve el problema N+1

Si usáramos `cursoRepo.findAll()` y luego iteráramos los cursos accediendo a `getEstudiantes()` por cada uno, Hibernate emitiría:

- **1 consulta** `SELECT * FROM cursos` para traer los cursos.
- **N consultas** `SELECT * FROM curso_estudiante WHERE curso_id = ?` (una por curso).

Eso es **N+1 consultas SQL** — degradación de rendimiento cuando hay muchos cursos.

En este proyecto, `CursoRepository.findAllConEstudiantes()` usa JPQL con **`LEFT JOIN FETCH`**:

```java
@Query("SELECT DISTINCT c FROM Curso c LEFT JOIN FETCH c.estudiantes")
List<Curso> findAllConEstudiantes();
```

Hibernate genera una **única consulta SQL** que trae cursos + estudiantes inscritos en un solo roundtrip:

```sql
SELECT DISTINCT c.*, e.*
FROM cursos c
LEFT JOIN curso_estudiante ce ON ce.curso_id = c.id
LEFT JOIN estudiantes e ON e.id = ce.estudiante_id
```

El `DISTINCT` elimina los duplicados que aparecen cuando un curso tiene varios estudiantes (el JOIN multiplica las filas).

## 🔁 Helper methods y consistencia bidireccional

En una relación bidireccional, **ambos lados** deben actualizarse al mismo tiempo para que el estado en memoria refleje lo que está en BD. Si solo modificas un lado, el otro queda desincronizado hasta la próxima recarga.

La entidad `Curso` expone helper methods que sincronizan ambos lados:

```java
public void agregarEstudiante(Estudiante e) {
    this.estudiantes.add(e);   // lado propietario
    e.getCursos().add(this);   // lado inverso
}

public void quitarEstudiante(Estudiante e) {
    this.estudiantes.remove(e);
    e.getCursos().remove(this);
}
```

El `CursoService` siempre usa estos métodos al inscribir / desinscribir, evitando datos inconsistentes en memoria y `LazyInitializationException` aguas abajo.

## 🗄 Esquema generado por Hibernate

```sql
CREATE TABLE cursos (
    id        BIGINT       NOT NULL AUTO_INCREMENT,
    nombre    VARCHAR(150) NOT NULL,
    creditos  INT          NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE curso_estudiante (
    curso_id       BIGINT NOT NULL,
    estudiante_id  BIGINT NOT NULL,
    PRIMARY KEY (curso_id, estudiante_id),
    CONSTRAINT FK_curso_estudiante_curso FOREIGN KEY (curso_id) REFERENCES cursos(id),
    CONSTRAINT FK_curso_estudiante_estudiante FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id)
) ENGINE=InnoDB;
```

Verificar en MySQL:

```sql
USE estudiantes_db;
SHOW TABLES;                       -- cursos, curso_estudiante, estudiantes
DESCRIBE curso_estudiante;         -- curso_id, estudiante_id
SELECT * FROM curso_estudiante;    -- filas de inscripcion
```

## 📸 Capturas de pantalla

### Consola Hibernate: creación de la tabla de unión
![Consola Hibernate](docs/capturas/01-consola-jointable.png)

### Lista de cursos con estudiantes inscritos
![Lista cursos](docs/capturas/02-lista-cursos.png)

### Pantalla de inscripción (2 columnas: inscritos / disponibles)
![Pantalla inscripción](docs/capturas/03-inscribir.png)

### Detalle del estudiante mostrando sus cursos
![Detalle estudiante](docs/capturas/04-detalle-estudiante.png)

### MySQL: SELECT * FROM curso_estudiante
![MySQL tabla unión](docs/capturas/05-mysql-jointable.png)

### Evidencia de JOIN FETCH (una sola consulta, sin N+1)
![SQL JOIN FETCH](docs/capturas/06-sql-join-fetch.png)

## ✅ Checklist de verificación

- [x] Al iniciar, Hibernate genera la tabla `curso_estudiante` con las columnas `curso_id` y `estudiante_id` y las claves foráneas.
- [x] `SHOW TABLES` en MySQL muestra `cursos`, `estudiantes` y `curso_estudiante`.
- [x] Se pueden crear al menos 3 cursos desde `/cursos/nuevo`.
- [x] Se pueden inscribir al menos 2 estudiantes en cada curso.
- [x] `SELECT * FROM curso_estudiante` muestra las filas de inscripción.
- [x] Desinscribir un estudiante elimina la fila de `curso_estudiante` pero **no** de `estudiantes`.
- [x] Con `spring.jpa.show-sql=true`, al listar cursos aparece **una sola consulta** con JOIN (no N+1).
- [x] La vista `/estudiantes/ver/{id}` muestra los cursos del estudiante (consulta inversa funcional).

## 📄 Licencia

Proyecto académico — Universidad de Santander, 2026.
