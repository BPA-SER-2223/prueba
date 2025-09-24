package org.example;

import java.util.ArrayList;

public class PrismaRectangular implements FiguraGeometrica {
    private double largo;
    private double ancho;
    private double altura;

    public PrismaRectangular(double radio, double ancho, double altura) {
        this.largo = radio;
        this.ancho = ancho;
        this.altura = altura;
    }

    @Override
    public double calcularVolumen() {
        return largo * ancho * altura;
    }

    @Override
    public double calcularArea() {
        return 2 * (largo * ancho + largo * altura + ancho * altura);
    }

    @Override
    public double calcularPerimetro() {
        return 4 * (largo + ancho + altura);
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