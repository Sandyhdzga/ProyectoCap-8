/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inicarreglo;

/**
 *
 * @author Lenovo
 */
public class InicArreglo {

    public static void main(String[] args) {
        final int LONGITUD_ARREGLO = 10; // declara la constante
        int arreglo[] = new int[LONGITUD_ARREGLO]; // crea el arreglo

        // calcula el valor para cada elemento del arreglo
        for (int contador = 0; contador < arreglo.length; contador++) {
            arreglo[contador] = 2 + 2 * contador;
        }

        System.out.printf("%s%8s\n", "Indice", "Valor"); // encabezados de columnas

        // imprime el valor de cada elemento del arreglo
        for (int contador = 0; contador < arreglo.length; contador++) {
            System.out.printf("%5d%8d\n", contador, arreglo[contador]);
        }
    }
}
