package com.example;

public class Triangulo extends FiguraGeometrica{
    private double base;
    private double altura;
    public Triangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area(){
        return base * altura;
    }


    @Override
    public void execute() {
        System.out.println("Triangulo "+"area: "+area());

    }
}