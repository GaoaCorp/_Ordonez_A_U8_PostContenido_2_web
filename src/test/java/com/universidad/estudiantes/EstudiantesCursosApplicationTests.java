package com.universidad.estudiantes;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Test de integracion basico: verifica que el contexto de Spring Boot
 * (incluyendo las entidades Estudiante y Curso con su relacion @ManyToMany,
 * los repositorios y el CursoService) se carga correctamente.
 * <p>
 * Usa el perfil 'dev' para levantar H2 en memoria y no requerir MySQL
 * durante la ejecucion de los tests.
 */
@SpringBootTest
@ActiveProfiles("dev")
class EstudiantesCursosApplicationTests {

    @Test
    void contextLoads() {
        // Si algun bean falla al construirse el test falla.
    }
}
