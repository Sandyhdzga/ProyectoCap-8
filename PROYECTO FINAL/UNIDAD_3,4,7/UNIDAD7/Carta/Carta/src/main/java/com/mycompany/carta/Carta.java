/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.carta;

/**
 *
 * @author Lenovo
 */
public class Carta {

    public static void main(String[] args) {}
   
    private String cara;
    private String palo; 

    // el constructor de dos argumentos inicializa la cara y el palo de la carta
    public Carta(String caraCarta, String paloCarta) {
        cara = caraCarta; // inicializa la cara de la carta
        palo = paloCarta; // inicializa la palo de la carta
    }

    // devuelve representación String de Carta
    public String toString() {
        return cara + " de " + palo;
    }
}

