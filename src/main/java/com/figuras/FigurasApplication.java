package com.figuras;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación Spring Boot.
 *
 * @SpringBootApplication activa automáticamente:
 *   - Escaneo de componentes (encuentra todos los @Controller, @Service, etc.)
 *   - Configuración automática de Spring
 *   - Servidor web embebido (Tomcat)
 */
@SpringBootApplication
public class FigurasApplication {

    public static void main(String[] args) {
        SpringApplication.run(FigurasApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  Sistema de Figuras Geométricas");
        System.out.println("  API corriendo en http://localhost:8080");
        System.out.println("========================================\n");
    }
}
