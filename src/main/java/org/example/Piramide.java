package org.example;

import java.util.ArrayList;

public class Piramide implements FiguraGeometrica {
    private double base;
    private double altura;
    private double apotema;

    public Piramide(double base, double altura, double apotema) {
        this.base = base;
        this.altura = altura;
        this.apotema = apotema;
    }

    @Override
    public double calcularVolumen() {
        return (1 / 3) * base * base * altura;
    }

    @Override
    public double calcularArea() {
        return base * base + 4 * ((base * apotema) / 2);
    }

    @Override
    public double calcularPerimetro() {
        return 4 * base;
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