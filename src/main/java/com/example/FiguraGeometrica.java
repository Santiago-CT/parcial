package com.example;

import java.util.ArrayList;

public abstract class FiguraGeometrica implements ICommandFigura {
    private String nombre;

    public double area;
    double promedio = 0;
    public double obtenerPromedio(){
        promedio += this.area;
        return promedio;
    }

    public String toString;

    public abstract double area();
}
