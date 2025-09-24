package org.example;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.ArrayList;

@WebService(endpointInterface = "org.example.FiguraGeometrica",
        name = "FiguraGeometrica",
        targetNamespace = "http://example.org/")
public class Calculadora implements FiguraGeometrica {

    @Override
    @WebMethod(operationName = "calcularVolumen")
    public double calcularVolumen() {
        return 0;
    }

    @Override
    @WebMethod(operationName = "calcularArea")
    public double calcularArea() {
        return 0;
    }

    @Override
    @WebMethod(operationName = "calcularPerimetro")
    public double calcularPerimetro() {
        return 0;
    }

    @Override
    @WebMethod(operationName = "calcularVolumenAreaPerimetro")
    public ResultadoFigura calcularVolumenAreaPerimetro() {
        return new ResultadoFigura(0, 0, 0);
    }

    @WebMethod(operationName = "calcularFigura")
    @Override
    public ArrayList<String> numeroParametrosFigura(int figura) {
        ArrayList<String> parametros = new ArrayList<>();
        switch (figura) {
            case 1:
                parametros.add("Radio");parametros.add("Altura");
                return parametros;
            case 2:
                parametros.add("Radio");
                return parametros;
            case 3:
                parametros.add("Arista");
                return parametros;
            case 4:
                parametros.add("Largo");parametros.add("Ancho");parametros.add("Altura");
                return parametros;
            case 5:
                parametros.add("Base");parametros.add("Altura");parametros.add("Apotema");
                return parametros;
            case 6:
                parametros.add("Radio");parametros.add("Altura");parametros.add("Generatriz");
                return parametros;
            default: return parametros;
        }
    }

    @Override
    public String rresultadoFigura(int figura, ArrayList<Double> apartados) {
        ResultadoFigura resultadoFigura = null;
        switch (figura) {
            case 1:
                Cilindro cilindro = new Cilindro(apartados.get(0), apartados.get(1));
                resultadoFigura = new ResultadoFigura(cilindro.calcularVolumen(), cilindro.calcularArea(), cilindro.calcularPerimetro());
                return resultadoFigura.getResultadoFigura();
            case 2:
                Esfera esfera = new Esfera(apartados.get(0));
                resultadoFigura = new ResultadoFigura(esfera.calcularVolumen(), esfera.calcularArea(), esfera.calcularPerimetro());
                return resultadoFigura.getResultadoFigura();
            case 3:
                Cubo cubo = new Cubo(apartados.get(0));
                resultadoFigura = new ResultadoFigura(cubo.calcularVolumen(), cubo.calcularArea(), cubo.calcularPerimetro());
                return resultadoFigura.getResultadoFigura();
            case 4:
                PrismaRectangular prismaRectangular = new PrismaRectangular(apartados.get(0), apartados.get(1), apartados.get(2));
                resultadoFigura = new ResultadoFigura(prismaRectangular.calcularVolumen(), prismaRectangular.calcularArea(), prismaRectangular.calcularPerimetro());
                return resultadoFigura.getResultadoFigura();
            case 5:
                Piramide piramide = new Piramide(apartados.get(0), apartados.get(1), apartados.get(2));
                resultadoFigura = new ResultadoFigura(piramide.calcularVolumen(), piramide.calcularArea(), piramide.calcularPerimetro());
                return resultadoFigura.getResultadoFigura();
            case 6:
                Cono cono = new Cono(apartados.get(0), apartados.get(1), apartados.get(2));
                resultadoFigura = new ResultadoFigura(cono.calcularVolumen(), cono.calcularArea(), cono.calcularPerimetro());
                return resultadoFigura.getResultadoFigura();
            default:
                return "";
        }
    }
}
