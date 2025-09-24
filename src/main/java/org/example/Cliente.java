package org.example;

import org.example.clases.*;
import org.example.clases.FiguraGeometrica;

import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws MalformedURLException {
        CalculadoraService service = new CalculadoraService();
        FiguraGeometrica figuraGeometrica = service.getFiguraGeometricaPort();

        ArrayList<Double> apartados = new ArrayList();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Elige una figura geometrica:\n" +
                "\t1. Cilindro\n\t2. Esfera\n\t3. Cubo\n\t4. Prisma Restangular\n\t5. Pirámide\n\t6. Cono");

        int figura = scanner.nextInt();

        while(figura < 1 || figura > 6) {
            System.out.print("Número fuera de rango, intentalo otra vez: ");
            figura = scanner.nextInt();
        }
        try {
            Scanner scanner2 = new Scanner(System.in);
            for (int i = 0; i < figuraGeometrica.numeroParametrosFigura(figura).size(); i++) {
                System.out.print(figuraGeometrica.numeroParametrosFigura(figura).get(i) + ": ");
                double apartado = scanner2.nextDouble();
                apartados.add(apartado);
            }
            System.out.println(figuraGeometrica.rresultadoFigura(figura, apartados));
        }catch (Exception e) {
            System.out.println("Algo fallo al introducir un dato o al realizar una operación desde el servidor.");
        }
    }
}