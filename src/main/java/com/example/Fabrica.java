package com.example;

public class Fabrica {
    private static Fabrica instance;
    public static Fabrica getInstance(){
        if(instance == null){
            instance = new Fabrica();
        }
        return instance;
    }

    public Triangulo crearTriangulo(double lado1, double lado2){
        return new Triangulo(lado1, lado2);
    }
    public Circulo crearCirculo(double radio){
        return new Circulo(radio);
    }
    public Rectangulo crearRectangulo(double lado1, double lado2){
        return new Rectangulo(lado1, lado2);
    }

}
