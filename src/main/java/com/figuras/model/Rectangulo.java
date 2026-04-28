package com.figuras.model;

import java.util.Map;

/**
 * Figura: Rectángulo
 * Parámetros: base, altura
 * Área      = base × altura
 * Perímetro = 2 × (base + altura)
 */
public class Rectangulo extends Figura {

    private double base   = 0;
    private double altura = 0;

    public Rectangulo() {}

    @Override
    public void aplicarParametros(Map<String, Double> params) {
        if (params.containsKey("base"))   this.base   = params.get("base");
        if (params.containsKey("altura")) this.altura = params.get("altura");
    }

    @Override
    public double perimetro() {
        return 2 * (base + altura);
    }

    @Override
    public double area() {
        return base * altura;
    }

    @Override
    public void setDefaultParams() {
        this.base   = 6;
        this.altura = 3;
    }

    @Override
    public String getNombre() {
        return "Rectangulo (base=" + base + ", altura=" + altura + ")";
    }
}
