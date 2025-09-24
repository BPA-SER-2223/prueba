package org.example;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.ArrayList;

@WebService(name = "FiguraGeometrica", targetNamespace = "http://example.org/")
public interface FiguraGeometrica {
    @WebMethod(operationName = "calcularVolumen")
    double calcularVolumen();

    @WebMethod(operationName = "calcularArea")
    double calcularArea();

    @WebMethod(operationName = "calcularPerimetro")
    double calcularPerimetro();

    @WebMethod(operationName = "calcularVolumenAreaPerimetro")
    ResultadoFigura calcularVolumenAreaPerimetro();

    @WebMethod
    ArrayList<String> numeroParametrosFigura(int figura);

    @WebMethod
    String rresultadoFigura(int figura, ArrayList<Double> apartados);
}