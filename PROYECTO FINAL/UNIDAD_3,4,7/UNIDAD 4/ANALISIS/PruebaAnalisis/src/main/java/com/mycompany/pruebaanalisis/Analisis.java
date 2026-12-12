/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebaanalisis;
import java.util.Scanner; 
/**
 *
 * @author Lenovo
 */
public class Analisis {
    public void procesarResultadosExamen() {
        Scanner entrada = new Scanner(System.in);

        int aprobados = 0;
        int reprobados = 0;
        int contadorEstudiantes = 1;
        int resultado;

        // Procesa 10 estudiantes usando un ciclo controlado por contador
        while (contadorEstudiantes <= 10) {
            System.out.print("Escriba el resultado (1 = aprobado, 2 = reprobado): ");
            resultado = entrada.nextInt();

            if (resultado == 1) {
                aprobados = aprobados + 1;
            } else {
                reprobados = reprobados + 1;
            }

            contadorEstudiantes = contadorEstudiantes + 1;
        }

        // Muestra los resultados
        System.out.printf("Aprobados: %d\nReprobados: %d\n", aprobados, reprobados);

        // Determina si más de 8 estudiantes aprobaron
        if (aprobados > 8) {
            System.out.println("Aumentar colegiatura");
        }
    }
}
