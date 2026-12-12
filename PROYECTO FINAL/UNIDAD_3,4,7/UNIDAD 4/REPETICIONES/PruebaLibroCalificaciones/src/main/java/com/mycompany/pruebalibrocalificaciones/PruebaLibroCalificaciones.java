/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pruebalibrocalificaciones;

/**
 *
 * @author Lenovo
 */
public class PruebaLibroCalificaciones {

    public static void main(String[] args) {
        // Se pasa el nombre del curso al constructor
        LibroCalificaciones miLibroCalificaciones = new LibroCalificaciones("CS101 Introducción a la programación en Java");
        
        miLibroCalificaciones.mostrarMensaje();
        miLibroCalificaciones.determinarPromedioClase();
    }
}

