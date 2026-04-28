package com.figuras.service;

import com.figuras.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Servicio principal del sistema. Orquesta toda la lógica:
 *
 * Cuando llega un request con clase="Circulo", radio=5:
 *
 * 1. ¿Existe como clase Java nativa? (Cuadrado, Circulo, Rectangulo, Triangulo)
 *    → Sí: instanciar directamente
 *
 * 2. ¿Existe como archivo .groovy en resources/scripts/?
 *    → Sí: compilar y usar el motor Groovy
 *
 * 3. ¿Existe en el servicio externo?
 *    → Sí: obtener el código Groovy, compilar y usar
 *
 * 4. Ninguno de los anteriores → lanzar error descriptivo
 */
@Service
public class FiguraService {

    private final GroovyService groovyService;
    private final ExternoService externoService;

    // Paquete donde están las figuras Java nativas
    private static final String PAQUETE = "com.figuras.model.";

    // Figuras que existen como clases Java compiladas
    private static final List<String> FIGURAS_NATIVAS = List.of(
        "Cuadrado", "Circulo", "Rectangulo", "Triangulo"
    );

    public FiguraService(GroovyService groovyService, ExternoService externoService) {
        this.groovyService  = groovyService;
        this.externoService = externoService;
    }

    /**
     * Método principal: dado un nombre de clase y parámetros,
     * devuelve la respuesta con área y perímetro calculados.
     */
    public FiguraResponse calcular(FiguraRequest request) {
        String clase  = request.getClase();
        Map<String, Double> params = request.getParametros();

        // ══ PASO 1: Intentar como clase Java nativa ══
        if (FIGURAS_NATIVAS.contains(clase)) {
            Figura figura = instanciarJava(clase, params);
            return new FiguraResponse(
                figura.getNombre(),
                redondear(figura.perimetro()),
                redondear(figura.area()),
                "JAVA_NATIVO"
            );
        }

        // ══ PASO 2: Intentar como script Groovy local ══
        IFigura figuraGroovyLocal = groovyService.cargarDesdeArchivo(clase, params);
        if (figuraGroovyLocal != null) {
            return new FiguraResponse(
                figuraGroovyLocal.getNombre(),
                redondear(figuraGroovyLocal.perimetro()),
                redondear(figuraGroovyLocal.area()),
                "GROOVY_LOCAL"
            );
        }

        // ══ PASO 3: Intentar desde servicio externo ══
        String codigoExterno = externoService.obtenerCodigoFigura(clase);
        if (codigoExterno != null) {
            IFigura figuraExterna = groovyService.compilarYInstanciar(codigoExterno, params);
            return new FiguraResponse(
                figuraExterna.getNombre(),
                redondear(figuraExterna.perimetro()),
                redondear(figuraExterna.area()),
                "GROOVY_EXTERNO"
            );
        }

        // ══ PASO 4: No encontrado ══
        throw new RuntimeException(
            "Figura no encontrada: '" + clase + "'. " +
            "Figuras nativas: " + FIGURAS_NATIVAS + ". " +
            "Puedes agregar un archivo " + clase + ".groovy en resources/scripts/ " +
            "o consultar las figuras externas en /api/externo/figuras"
        );
    }

    /**
     * Lista todas las figuras disponibles en el sistema.
     */
    public List<String> listarFiguras() {
        List<String> todas = new ArrayList<>(FIGURAS_NATIVAS);
        todas.addAll(groovyService.listarScriptsDisponibles());
        todas.addAll(externoService.listarFigurasExternas());
        return todas;
    }

    // ─── Métodos privados ───

    /**
     * Instancia una clase Java nativa por reflexión y aplica parámetros.
     */
    private Figura instanciarJava(String nombreClase, Map<String, Double> params) {
        try {
            Class<?> clazz = Class.forName(PAQUETE + nombreClase);
            Figura figura  = (Figura) clazz.getDeclaredConstructor().newInstance();

            if (params != null && !params.isEmpty()) {
                figura.aplicarParametros(params);
            } else {
                figura.setDefaultParams();
            }

            return figura;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Clase no encontrada: " + PAQUETE + nombreClase);
        } catch (Exception e) {
            throw new RuntimeException("Error instanciando " + nombreClase + ": " + e.getMessage());
        }
    }

    /** Redondea a 2 decimales para una respuesta más limpia */
    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
