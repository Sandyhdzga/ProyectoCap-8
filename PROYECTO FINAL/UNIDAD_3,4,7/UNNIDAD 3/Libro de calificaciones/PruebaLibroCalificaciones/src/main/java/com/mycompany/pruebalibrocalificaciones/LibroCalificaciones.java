/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebalibrocalificaciones;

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
        System.out.printf("Bienvenido al libro de calificaciones para:\n%s!\n", obtenerNombreDelCurso());
    }
}
    