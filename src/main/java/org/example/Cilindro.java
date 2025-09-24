package org.example;

import java.util.ArrayList;

public class Cilindro implements FiguraGeometrica {
    private double radio;
    private double altura;

    public Cilindro(double radio, double altura) {
        this.radio = radio;
        this.altura = altura;
    }

    @Override
    public double calcularVolumen() {
        return Math.PI * radio * radio * altura;
    }

    @Override
    public double calcularArea() {
        return 2 * Math.PI * radio * (radio + altura);
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public ResultadoFigura calcularVolumenAreaPerimetro() {
        return new ResultadoFigura(calcularVolumen(), calcularArea(), calcularPerimetro());
    }

    @Override
    public ArrayList<String> numeroParametrosFigura(int figura) {
        ArrayList<String> a = new ArrayList<>();
        return a;
    }

    @Override
    public String rresultadoFigura(int figura, ArrayList<Double> apartados) {
        return "";
    }
}