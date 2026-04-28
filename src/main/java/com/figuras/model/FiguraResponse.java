package com.figuras.model;

/**
 * DTO de respuesta: lo que el sistema devuelve al usuario en JSON.
 *
 * Ejemplo de respuesta:
 * {
 *   "figura": "Circulo (radio=5.0)",
 *   "perimetro": 31.41,
 *   "area": 78.53,
 *   "origen": "JAVA_NATIVO"
 * }
 *
 * El campo "origen" indica si la figura vino de:
 *   - JAVA_NATIVO  → clase Java ya compilada
 *   - GROOVY_LOCAL → script .groovy en la carpeta resources/scripts
 *   - GROOVY_EXTERNO → código obtenido de un servicio externo
 */
public class FiguraResponse {

    private String figura;
    private double perimetro;
    private double area;
    private String origen;

    public FiguraResponse() {}

    public FiguraResponse(String figura, double perimetro, double area, String origen) {
        this.figura    = figura;
        this.perimetro = perimetro;
        this.area      = area;
        this.origen    = origen;
    }

    // ── Getters y Setters ──

    public String getFigura()         { return figura; }
    public void setFigura(String f)   { this.figura = f; }

    public double getPerimetro()           { return perimetro; }
    public void setPerimetro(double p)     { this.perimetro = p; }

    public double getArea()                { return area; }
    public void setArea(double a)          { this.area = a; }

    public String getOrigen()              { return origen; }
    public void setOrigen(String o)        { this.origen = o; }
}
