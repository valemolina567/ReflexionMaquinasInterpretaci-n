package com.figuras.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.HashMap;

/**
 * Servicio que simula consumir una API externa.
 *
 * En un proyecto real, este servicio haría una petición HTTP a una URL
 * externa y obtendría el código Groovy de una figura desconocida.
 *
 * Como la asignación no provee una URL real, simulamos el servidor
 * externo aquí mismo: cuando alguien pide "Pentagono", devolvemos
 * el código Groovy de esa figura como si viniera de internet.
 *
 * La URL simulada está en: GET /api/externo/figura/{nombre}
 */
@Service
public class ExternoService {

    /**
     * "Repositorio" de figuras externas simuladas.
     * Cada clave es el nombre de la clase, el valor es su código Groovy.
     */
    private static final Map<String, String> FIGURAS_EXTERNAS = new HashMap<>();

    static {
        // ── Pentágono ──
        FIGURAS_EXTERNAS.put("Pentagono",
            """
            import com.figuras.model.IFigura
            import java.util.Map

            class Pentagono implements IFigura {
                private double lado = 0

                void aplicarParametros(Map<String, Double> params) {
                    if (params.containsKey("lado")) this.lado = params.get("lado")
                }

                double perimetro() { return lado * 5 }

                double area() {
                    // Fórmula: (5/4) × lado² × √(1 + 2/√5)
                    return (5.0 / 4.0) * lado * lado * Math.sqrt(1 + (2.0 / Math.sqrt(5)))
                }

                void setDefaultParams() { this.lado = 6 }

                String getNombre() { return "Pentagono (lado=" + lado + ")" }
            }
            """
        );

        // ── Hexágono ──
        FIGURAS_EXTERNAS.put("Hexagono",
            """
            import com.figuras.model.IFigura
            import java.util.Map

            class Hexagono implements IFigura {
                private double lado = 0

                void aplicarParametros(Map<String, Double> params) {
                    if (params.containsKey("lado")) this.lado = params.get("lado")
                }

                double perimetro() { return lado * 6 }

                double area() {
                    // Fórmula: (3√3 / 2) × lado²
                    return (3 * Math.sqrt(3) / 2) * lado * lado
                }

                void setDefaultParams() { this.lado = 4 }

                String getNombre() { return "Hexagono (lado=" + lado + ")" }
            }
            """
        );

        // ── Rombo ──
        FIGURAS_EXTERNAS.put("Rombo",
            """
            import com.figuras.model.IFigura
            import java.util.Map

            class Rombo implements IFigura {
                private double diagonal1 = 0
                private double diagonal2 = 0

                void aplicarParametros(Map<String, Double> params) {
                    if (params.containsKey("diagonal1")) this.diagonal1 = params.get("diagonal1")
                    if (params.containsKey("diagonal2")) this.diagonal2 = params.get("diagonal2")
                }

                double perimetro() {
                    double lado = Math.sqrt((diagonal1/2)**2 + (diagonal2/2)**2)
                    return lado * 4
                }

                double area() { return (diagonal1 * diagonal2) / 2 }

                void setDefaultParams() { this.diagonal1 = 8; this.diagonal2 = 6 }

                String getNombre() { return "Rombo (d1=" + diagonal1 + ", d2=" + diagonal2 + ")" }
            }
            """
        );
    }

    /**
     * Obtiene el código Groovy de una figura externa por nombre.
     *
     * @param nombre nombre de la clase (ej: "Pentagono")
     * @return código Groovy como String, o null si no existe
     */
    public String obtenerCodigoFigura(String nombre) {
        return FIGURAS_EXTERNAS.get(nombre);
    }

    /**
     * Lista los nombres de todas las figuras disponibles externamente.
     */
    public java.util.List<String> listarFigurasExternas() {
        return new java.util.ArrayList<>(FIGURAS_EXTERNAS.keySet());
    }
}
