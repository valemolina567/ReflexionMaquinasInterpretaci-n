package com.figuras.model;

import java.util.Map;

/**
 * Figura: Círculo
 * Parámetros: radio
 * Área      = π × radio²
 * Perímetro = 2 × π × radio
 */
public class Circulo extends Figura {

    private double radio = 0;

    public Circulo() {}

    @Override
    public void aplicarParametros(Map<String, Double> params) {
        if (params.containsKey("radio")) {
            this.radio = params.get("radio");
        }
    }

    @Override
    public double perimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }

    @Override
    public void setDefaultParams() {
        this.radio = 5;
    }

    @Override
    public String getNombre() {
        return "Circulo (radio=" + radio + ")";
    }
}
