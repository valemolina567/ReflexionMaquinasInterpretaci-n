package com.figuras.model;

/**
 * Clase abstracta base para todas las figuras.
 * Implementa IFigura y agrega comportamiento compartido.
 *
 * Las subclases DEBEN implementar:
 *   - perimetro()
 *   - area()
 *   - setDefaultParams()
 *   - getNombre()
 */
public abstract class Figura implements IFigura {

    /**
     * Aplica los parámetros recibidos en el request HTTP.
     * Cada figura sobreescribe este método para aceptar sus propios parámetros.
     *
     * @param params mapa de nombre→valor (ej: {"radio": 5})
     */
    public void aplicarParametros(java.util.Map<String, Double> params) {
        // Por defecto no hace nada; cada subclase sobreescribe si necesita
    }
}
