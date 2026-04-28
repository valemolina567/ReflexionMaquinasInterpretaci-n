package com.figuras.service;

import com.figuras.model.IFigura;
import groovy.lang.GroovyClassLoader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

/**
 * Servicio que maneja la carga y compilación de clases Groovy
 * en tiempo de ejecución.
 *
 * ¿Cómo funciona?
 * 1. Recibe el nombre de una clase (ej: "Pentagono")
 * 2. Busca el archivo Pentagono.groovy en la carpeta de scripts
 * 3. Si lo encuentra, lo compila en memoria usando GroovyClassLoader
 * 4. Instancia la clase y la devuelve como IFigura
 *
 * También puede cargar código Groovy directamente como String,
 * útil cuando el código viene de un servicio externo.
 */
@Service
public class GroovyService {

    @Value("${figuras.scripts.path}")
    private String scriptsPath;

    /**
     * Intenta cargar una figura desde un archivo .groovy local.
     *
     * @param nombreClase nombre de la clase (ej: "Pentagono")
     * @param params      parámetros a aplicar a la figura
     * @return la figura instanciada, o null si no existe el archivo
     */
    public IFigura cargarDesdeArchivo(String nombreClase, Map<String, Double> params) {
        Path rutaScript = Paths.get(scriptsPath, nombreClase + ".groovy");

        if (!Files.exists(rutaScript)) {
            return null; // El archivo no existe, no es un error
        }

        try {
            String codigoGroovy = Files.readString(rutaScript);
            return compilarYInstanciar(codigoGroovy, params);
        } catch (IOException e) {
            throw new RuntimeException("Error leyendo el script Groovy: " + rutaScript, e);
        }
    }

    /**
     * Compila y ejecuta código Groovy recibido como String.
     * Usado cuando el código viene de un servicio externo.
     *
     * @param codigoGroovy código fuente Groovy como texto
     * @param params       parámetros a aplicar a la figura
     * @return la figura instanciada
     */
    public IFigura compilarYInstanciar(String codigoGroovy, Map<String, Double> params) {
        // GroovyClassLoader compila el código en memoria (sin guardar archivos)
        try (GroovyClassLoader loader = new GroovyClassLoader()) {

            // 1. Compilar el código Groovy → obtener una clase Java
            Class<?> clazz = loader.parseClass(codigoGroovy);

            // 2. Instanciar la clase (crear un objeto)
            Object instancia = clazz.getDeclaredConstructor().newInstance();

            // 3. Verificar que implementa IFigura
            if (!(instancia instanceof IFigura figura)) {
                throw new RuntimeException(
                    "La clase Groovy no implementa IFigura: " + clazz.getName()
                );
            }

            // 4. Aplicar parámetros o usar defaults
            if (params != null && !params.isEmpty()) {
                // Llamar aplicarParametros si existe (reflexión)
                try {
                    clazz.getMethod("aplicarParametros", Map.class).invoke(instancia, params);
                } catch (NoSuchMethodException e) {
                    figura.setDefaultParams();
                }
            } else {
                figura.setDefaultParams();
            }

            return figura;

        } catch (Exception e) {
            throw new RuntimeException("Error compilando Groovy: " + e.getMessage(), e);
        }
    }

    /**
     * Lista todos los scripts .groovy disponibles en la carpeta de scripts.
     */
    public java.util.List<String> listarScriptsDisponibles() {
        File carpeta = new File(scriptsPath);
        if (!carpeta.exists()) return java.util.List.of();

        return java.util.Arrays.stream(carpeta.listFiles())
            .filter(f -> f.getName().endsWith(".groovy"))
            .map(f -> f.getName().replace(".groovy", ""))
            .toList();
    }
}
