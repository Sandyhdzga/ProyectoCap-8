/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tirardado;
import java.util.Random;
/**
 *
 * @author Lenovo
 */
public class TirarDado {

    public static void main(String[] args) {
        Random numerosAleatorios = new Random(); // generador de números aleatorios
        int frecuencia[] = new int[7]; // arreglo de contadores de frecuencia

        // tira el dado 6000 veces; usa el valor del dado como índice de frecuencia
        for (int tiro = 1; tiro <= 6000; tiro++) {
            ++frecuencia[1 + numerosAleatorios.nextInt(6)];
        }

        System.out.printf("%s%10s\n", "Cara", "Frecuencia");

        // imprime el valor de cada elemento del arreglo
        for (int cara = 1; cara < frecuencia.length; cara++) {
            System.out.printf("%4d%10d\n", cara, frecuencia[cara]);
        }
    }
}

