package com.figuras.controller;

import com.figuras.model.FiguraRequest;
import com.figuras.model.FiguraResponse;
import com.figuras.service.ExternoService;
import com.figuras.service.FiguraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST: define los endpoints (URLs) de la API.
 *
 * @RestController  → esta clase maneja peticiones HTTP y devuelve JSON
 * @RequestMapping  → todas las rutas empiezan con /api
 * @CrossOrigin     → permite peticiones desde el navegador (para la UI)
 *
 * ── Endpoints disponibles ──────────────────────────────────────────
 *
 * GET  /api/figuras
 *   → Lista todas las figuras disponibles (nativas + groovy + externas)
 *
 * POST /api/figura/calcular
 *   → Calcula área y perímetro de una figura
 *   → Body: { "clase": "Circulo", "parametros": { "radio": 5 } }
 *
 * GET  /api/externo/figuras
 *   → Lista las figuras disponibles en el "servicio externo"
 *
 * GET  /api/externo/figura/{nombre}
 *   → Devuelve el código Groovy de una figura externa
 *     (simula lo que haría una API externa real)
 * ───────────────────────────────────────────────────────────────────
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FiguraController {

    private final FiguraService figuraService;
    private final ExternoService externoService;

    public FiguraController(FiguraService figuraService, ExternoService externoService) {
        this.figuraService  = figuraService;
        this.externoService = externoService;
    }

    // ══════════════════════════════════════════
    //  GET /api/figuras
    //  Lista todas las figuras disponibles
    // ══════════════════════════════════════════
    @GetMapping("/figuras")
    public ResponseEntity<Map<String, Object>> listarFiguras() {
        return ResponseEntity.ok(Map.of(
            "figuras", figuraService.listarFiguras(),
            "total",   figuraService.listarFiguras().size(),
            "nota",    "Envía POST /api/figura/calcular con el nombre y parámetros"
        ));
    }

    // ══════════════════════════════════════════
    //  POST /api/figura/calcular
    //  Calcula área y perímetro
    // ══════════════════════════════════════════
    @PostMapping("/figura/calcular")
    public ResponseEntity<?> calcular(@RequestBody FiguraRequest request) {
        try {
            FiguraResponse response = figuraService.calcular(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of(
                "error",   e.getMessage(),
                "ayuda",   "Consulta GET /api/figuras para ver las figuras disponibles"
            ));
        }
    }

    // ══════════════════════════════════════════
    //  GET /api/externo/figuras
    //  Lista figuras del servicio externo
    // ══════════════════════════════════════════
    @GetMapping("/externo/figuras")
    public ResponseEntity<Map<String, Object>> listarFigurasExternas() {
        List<String> figuras = externoService.listarFigurasExternas();
        return ResponseEntity.ok(Map.of(
            "figuras_externas", figuras,
            "nota", "Estas figuras se compilan en tiempo de ejecución con Groovy"
        ));
    }

    // ══════════════════════════════════════════
    //  GET /api/externo/figura/{nombre}
    //  Devuelve el código Groovy de una figura
    //  (simula el servidor externo)
    // ══════════════════════════════════════════
    @GetMapping("/externo/figura/{nombre}")
    public ResponseEntity<?> obtenerFiguraExterna(@PathVariable String nombre) {
        String codigo = externoService.obtenerCodigoFigura(nombre);
        if (codigo == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(Map.of(
            "nombre", nombre,
            "codigo", codigo,
            "tipo",   "groovy"
        ));
    }

    // ══════════════════════════════════════════
    //  GET /api/health
    //  Verificar que la API está viva
    // ══════════════════════════════════════════
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
            "estado",  "OK",
            "mensaje", "Sistema de Figuras Geométricas funcionando"
        ));
    }
}
