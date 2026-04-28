import com.figuras.model.IFigura
import java.util.Map

/**
 * Elipse definida en Groovy.
 *
 * Para usar: POST /api/figura/calcular
 * Body: { "clase": "Elipse", "parametros": { "semiEjeA": 5, "semiEjeB": 3 } }
 *
 * Fórmulas:
 *   Perímetro ≈ π × [3(a+b) - √((3a+b)(a+3b))]  (aproximación de Ramanujan)
 *   Área      = π × a × b
 */
class Elipse implements IFigura {

    private double semiEjeA = 0
    private double semiEjeB = 0

    void aplicarParametros(Map<String, Double> params) {
        if (params.containsKey("semiEjeA")) this.semiEjeA = params.get("semiEjeA")
        if (params.containsKey("semiEjeB")) this.semiEjeB = params.get("semiEjeB")
    }

    double perimetro() {
        double a = semiEjeA, b = semiEjeB
        return Math.PI * (3*(a+b) - Math.sqrt((3*a+b)*(a+3*b)))
    }

    double area() {
        return Math.PI * semiEjeA * semiEjeB
    }

    void setDefaultParams() {
        this.semiEjeA = 5
        this.semiEjeB = 3
    }

    String getNombre() {
        return "Elipse-Groovy (a=" + semiEjeA + ", b=" + semiEjeB + ")"
    }
}
