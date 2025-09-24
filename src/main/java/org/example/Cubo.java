package org.example;

import java.util.ArrayList;

public class Cubo implements FiguraGeometrica{

    private double arista;

    public Cubo(double arista) {
        this.arista = arista;
    }

    @Override
    public double calcularVolumen() {
        return arista * arista * arista;
    }

    @Override
    public double calcularArea() {
        return 6 * arista * arista;
    }

    @Override
    public double calcularPerimetro() {
        return 12 * arista;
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
