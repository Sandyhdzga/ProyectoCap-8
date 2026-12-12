/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.graficobarras;

/**
 *
 * @author Lenovo
 */
public class GraficoBarras {

    public static void main(String[] args) {
        int arreglo[] = { 0, 0, 0, 0, 0, 0, 1, 2, 4, 2, 1 };

        System.out.println("Distribucion de calificaciones:");

        // Para cada elemento del arreglo, imprime una barra del gráfico
        for (int contador = 0; contador < arreglo.length; contador++) {
            // Imprime etiqueta de la barra ("00-09: ", ..., "90-99: ", "100: ")
            if (contador == 10) {
                System.out.printf("%5d: ", 100);
            } else {
                System.out.printf("%02d-%02d: ", contador * 10, contador * 10 + 9);
            }

            // Imprime barra de asteriscos
            for (int estrellas = 0; estrellas < arreglo[contador]; estrellas++) {
                System.out.print("*");
            }

            System.out.println(); // Inicia una nueva línea de salida
    }
}
}