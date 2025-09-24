package org.example;

public class ResultadoFigura {
    private double volumen;
    private double area;
    private double perimetro;

    public ResultadoFigura(double volumen, double area, double perimetro) {
        this.volumen = volumen;
        this.area = area;
        this.perimetro = perimetro;
    }

    public double getVolumen() {
        return volumen;
    }

    public void setVolumen(double volumen) {
        this.volumen = volumen;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    public String getResultadoFigura() {
        return "El resultado es:\n\tVolumen:" + volumen + "\n\tArea: " + area + "\n\tPerimetro: " + perimetro;
    }
}