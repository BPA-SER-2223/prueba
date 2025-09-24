package org.example;

import jakarta.xml.ws.Endpoint;

public class ServidorCalculadora {
    public static void main(String[] args) {

        Endpoint.publish("http://localhost:8080/calculadora", new Calculadora());
    }
}
