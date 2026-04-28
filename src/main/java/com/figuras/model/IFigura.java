package com.figuras.model;

/**
 * Contrato que TODA figura debe cumplir, sin importar si viene
 * de Java nativo o de un script Groovy cargado en tiempo de ejecución.
 *
 * Al ser una interfaz, garantiza que siempre podremos llamar
 * perimetro() y area() sin importar el origen de la clase.
 */
public interface IFigura {

    /** Calcula el perímetro de la figura */
    double perimetro();

    /** Calcula el área de la figura */
    double area();

    /** Configura los parámetros con valores por defecto */
    void setDefaultParams();

    /** Nombre descriptivo de la figura con sus dimensiones */
    String getNombre();
}
