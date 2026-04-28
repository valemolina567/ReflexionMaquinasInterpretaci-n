package com.figuras.model;

import java.util.Map;

/**
 * DTO (Data Transfer Object): representa el JSON que llega en el request HTTP.
 *
 * Ejemplo de JSON que el usuario envía:
 * {
 *   "clase": "Circulo",
 *   "parametros": { "radio": 5.0 }
 * }
 *
 * Si no se envían parámetros, se usan los valores por defecto de cada figura.
 */
public class FiguraRequest {

    /** Nombre de la clase (ej: "Circulo", "Pentagono") */
    private String clase;

    /** Parámetros de la figura (ej: {"radio": 5.0}) */
    private Map<String, Double> parametros;

    // ── Getters y Setters ──

    public String getClase() { return clase; }
    public void setClase(String clase) { this.clase = clase; }

    public Map<String, Double> getParametros() { return parametros; }
    public void setParametros(Map<String, Double> parametros) { this.parametros = parametros; }
}
