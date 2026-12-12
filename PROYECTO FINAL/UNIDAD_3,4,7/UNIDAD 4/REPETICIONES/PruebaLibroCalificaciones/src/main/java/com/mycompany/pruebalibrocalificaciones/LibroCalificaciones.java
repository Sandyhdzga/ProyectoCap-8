/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebalibrocalificaciones;
import java.util.Scanner;

/**
 *
 * @author Lenovo
 */
public class LibroCalificaciones {
    private String nombreDelCurso;

    public LibroCalificaciones(String nombre) {
        nombreDelCurso = nombre;
    }

    public void establecerNombreDelCurso(String nombre) {
        nombreDelCurso = nombre;
    }

    public String obtenerNombreDelCurso() {
        return nombreDelCurso;
    }

    public void mostrarMensaje() {
        System.out.println("Bienvenido al libro de calificaciones para " + obtenerNombreDelCurso());
    }

    // Nombre corregido para coincidir con el main
    public void determinarPromedioClase() {
        Scanner entrada = new Scanner(System.in);
        int total = 0;
        int contadorCalf = 1;
        int calificacion;
        int promedio;

        while (contadorCalf <= 10) {
            System.out.print("Escriba la calificacion: ");
            calificacion = entrada.nextInt();
            total = total + calificacion;
            contadorCalf = contadorCalf + 1;
        }

        promedio = total / 10;

        // Se usa '+' en lugar de ',' para concatenar en println
        System.out.println("\nEl total de las 10 calificaciones es: " + total);
        System.out.println("El promedio de la clase es: " + promedio);
    }
}