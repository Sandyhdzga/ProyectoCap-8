/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sumaarreglo;

/**
 *
 * @author Lenovo
 */
public class SumaArreglo {

    public static void main(String[] args) {
        int arreglo[]={ 87, 68, 94, 100, 83, 78, 85, 91, 76, 87};
        int total =0;
        for ( int contador = 0; contador < arreglo.length; contador++ )
        total += arreglo[contador];
        System.out.println("Total de elementos del arreglo: "+total);
        
    }
    
}
