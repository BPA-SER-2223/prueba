package org.example;

import java.util.ArrayList;

public class Esfera implements FiguraGeometrica{

    private double radio;

    public Esfera(double radio) {
        this.radio = radio;
    }

    public double calcularVolumen() {
        return ((double) 4 / 3) * Math.PI * radio * radio * radio;
    }

    public double calcularArea() {
        return 4 * Math.PI * radio * radio;
    }

    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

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