package com.example;
public class Circulo extends FiguraGeometrica{
    private double radio;
    public Circulo(double radio){
        this.radio = radio;
    }
    @Override
    public double area(){
        return Math.PI * radio * radio;
    }


    @Override
    public void execute() {
        System.out.println("Circulo "+"area: "+area());
    }
}