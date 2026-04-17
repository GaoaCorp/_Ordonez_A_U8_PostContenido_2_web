package com.universidad.estudiantes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicacion CRUD de Estudiantes con JPA.
 * <p>
 * {@code @SpringBootApplication} habilita:
 * - Configuracion automatica de Spring Boot (incluyendo el DataSource y
 *   la EntityManagerFactory de JPA/Hibernate a partir de
 *   {@code application.properties}).
 * - Escaneo de componentes en el paquete actual y subpaquetes
 *   ({@code @Controller}, {@code @Service}, {@code @Repository}).
 * - Tomcat embebido en el puerto configurado (8080 por defecto).
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@SpringBootApplication
public class EstudiantesApplication {

    public static void main(String[] args) {
        SpringApplication.run(EstudiantesApplication.class, args);
    }
}
