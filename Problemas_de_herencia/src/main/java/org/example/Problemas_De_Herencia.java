package org.example;

import java.util.Scanner;

public class Problemas_De_Herencia {

    static Scanner teclado;

    public static void calculo_area() {

        // TU CÓDIGO AQUÍ
            // Función f(x) = x^3 + 2x^2 - x
                // x*x*x + 2*x*x - x;

                  //número de rectángulos
        int rectangulos = teclado.nextInt();

                // límite superior de la funcion
        double max = 1;

                 // límite inferior
        double min = 0;

        // ancho de cada rectángulo
        double ancho = (max - min) / rectangulos;
        double suma = 0;
                // Suma
        for (int i = 0; i < rectangulos; i++) {

            double rango = min + i * ancho;  // punto izquierdo
            suma += funcion(rango) * ancho;

        }

        System.out.println("Aproximación del área = " + suma);



    } // casoDePrueba

    public static void main(String[] args) {

        //vector

        teclado = new java.util.Scanner(System.in);

        int numCasos = teclado.nextInt();

        for (int i = 0; i < numCasos; i++)
            calculo_area();


    }// main
    public static double funcion(double x) {

        System.out.println("Introduce el grado ");
        int grado = teclado.nextInt();
        System.out.println("Introduce los coeficientes ");

        for (int i = 0; i <= grado; i--) {

            x += grado;

            
        }

        return 0;
    }
} // class solution


