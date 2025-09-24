package org.example;

import java.util.ArrayList;

public class Cono implements FiguraGeometrica {
    private double radio;
    private double altura;
    private double generatriz;

    public Cono(double radio, double altura, double generatriz) {
        this.radio = radio;
        this.altura = altura;
        this.generatriz = generatriz;
    }

    @Override
    public double calcularVolumen() {
        return (1 / 3) * Math.PI * radio * radio * altura;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * (radio + generatriz);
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