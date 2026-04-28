import com.figuras.model.IFigura
import java.util.Map

/**
 * Pentágono regular definido en Groovy.
 *
 * Este archivo demuestra cómo el sistema puede cargar figuras
 * en tiempo de ejecución sin necesidad de recompilar el proyecto.
 *
 * Para usar: POST /api/figura/calcular
 * Body: { "clase": "Pentagono", "parametros": { "lado": 6 } }
 *
 * Fórmulas:
 *   Perímetro = lado × 5
 *   Área      = (5/4) × lado² × √(1 + 2/√5)
 */
class Pentagono implements IFigura {

    private double lado = 0

    void aplicarParametros(Map<String, Double> params) {
        if (params.containsKey("lado")) this.lado = params.get("lado")
    }

    double perimetro() {
        return lado * 5
    }

    double area() {
        return (5.0 / 4.0) * lado * lado * Math.sqrt(1 + (2.0 / Math.sqrt(5)))
    }

    void setDefaultParams() {
        this.lado = 6
    }

    String getNombre() {
        return "Pentagono-Groovy (lado=" + lado + ")"
    }
}
