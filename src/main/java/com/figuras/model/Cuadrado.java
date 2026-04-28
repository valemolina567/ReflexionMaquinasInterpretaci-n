package com.figuras.model;

import java.util.Map;

/**
 * Figura: Cuadrado
 * Parámetros: lado
 * Área      = lado²
 * Perímetro = lado × 4
 */
public class Cuadrado extends Figura {

    private double lado = 0;

    public Cuadrado() {}

    @Override
    public void aplicarParametros(Map<String, Double> params) {
        if (params.containsKey("lado")) {
            this.lado = params.get("lado");
        }
    }

    @Override
    public double perimetro() {
        return lado * 4;
    }

    @Override
    public double area() {
        return lado * lado;
    }

    @Override
    public void setDefaultParams() {
        this.lado = 4;
    }

    @Override
    public String getNombre() {
        return "Cuadrado (lado=" + lado + ")";
    }
}
