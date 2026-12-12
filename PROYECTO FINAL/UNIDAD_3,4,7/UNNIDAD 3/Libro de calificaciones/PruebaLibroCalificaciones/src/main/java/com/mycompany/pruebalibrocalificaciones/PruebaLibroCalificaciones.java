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
        // Se pasan los nombres de los cursos al constructor
        LibroCalificaciones libroCalificaciones1 = new LibroCalificaciones("CS101 Introduccion a la programacion en Java");
        LibroCalificaciones libroCalificaciones2 = new LibroCalificaciones("CS102 Estructuras de datos en Java");

        // Comillas rectas y paréntesis () al llamar al método
        System.out.printf("El nombre del curso de libroCalificaciones1 es: %s\n", libroCalificaciones1.obtenerNombreDelCurso());
        System.out.printf("El nombre del curso de libroCalificaciones2 es: %s\n", libroCalificaciones2.obtenerNombreDelCurso());
    }
}

