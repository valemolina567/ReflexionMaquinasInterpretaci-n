package com.figuras.model;

import java.util.Map;

/**
 * Figura: Triángulo
 * Parámetros: lado1, lado2, lado3, altura
 * Área      = (base × altura) / 2  (base = lado3)
 * Perímetro = lado1 + lado2 + lado3
 */
public class Triangulo extends Figura {

    private double lado1  = 0;
    private double lado2  = 0;
    private double lado3  = 0;
    private double altura = 0;

    public Triangulo() {}

    @Override
    public void aplicarParametros(Map<String, Double> params) {
        if (params.containsKey("lado1"))  this.lado1  = params.get("lado1");
        if (params.containsKey("lado2"))  this.lado2  = params.get("lado2");
        if (params.containsKey("lado3"))  this.lado3  = params.get("lado3");
        if (params.containsKey("altura")) this.altura = params.get("altura");
    }

    @Override
    public double perimetro() {
        return lado1 + lado2 + lado3;
    }

    @Override
    public double area() {
        return (lado3 * altura) / 2.0;
    }

    @Override
    public void setDefaultParams() {
        this.lado1  = 4;
        this.lado2  = 4;
        this.lado3  = 4;
        this.altura = (Math.sqrt(3) / 2) * 4;
    }

    @Override
    public String getNombre() {
        return "Triangulo (lados=" + lado1 + "," + lado2 + "," + lado3 + ", altura=" + altura + ")";
    }
}
