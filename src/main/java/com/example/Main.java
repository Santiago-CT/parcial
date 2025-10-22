package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<FiguraGeometrica> figuraGeometricas;
        CommandManager  commandManager = new CommandManager();

        figuraGeometricas = new ArrayList<>();
        Fabrica fabrica = Fabrica.getInstance();
        FiguraGeometrica rectangulo1 = fabrica.crearRectangulo(5,6);
        FiguraGeometrica rectangulo2 = fabrica.crearRectangulo(8,6);
        FiguraGeometrica circulo1 = fabrica.crearCirculo(5);
        FiguraGeometrica circulo2 = fabrica.crearCirculo(8);
        FiguraGeometrica circulo3 = fabrica.crearCirculo(10);
        FiguraGeometrica triangulo1 = fabrica.crearTriangulo(5,6);
        FiguraGeometrica triangulo2 = fabrica.crearTriangulo(8,4);
        FiguraGeometrica triangulo3 = fabrica.crearTriangulo(12,7);
        figuraGeometricas.add(rectangulo1);
        figuraGeometricas.add(rectangulo2);
        figuraGeometricas.add(circulo1);
        figuraGeometricas.add(circulo2);
        figuraGeometricas.add(circulo3);
        figuraGeometricas.add(triangulo1);
        figuraGeometricas.add(triangulo2);
        figuraGeometricas.add(triangulo3);

        double promedio=0;

        for(int i = 0; i < figuraGeometricas.size(); i++){
            figuraGeometricas.get(i).execute();
            promedio += figuraGeometricas.get(i).area();
        }
        System.out.println("Promedio: "+promedio/ figuraGeometricas.size());
    }
}