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
        int arregloCalif[] = { 87, 68, 94, 100, 83, 78, 85, 91, 76, 87 };

        LibroCalificaciones miLibroCalificaciones = new LibroCalificaciones(
            "CS101 Introduccion a la programacion en Java", arregloCalif);
        miLibroCalificaciones.mostrarMensaje();
        miLibroCalificaciones.procesarCalificaciones();
    }
    }
