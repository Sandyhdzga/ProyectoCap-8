/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebacuenta;

/**
 *
 * @author Lenovo
 */
public class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        // Valida que saldoInicial sea mayor que 0.0;
        // si no lo es, saldo se inicializa con el valor predeterminado 0.0
        if (saldoInicial > 0.0) {
            saldo = saldoInicial;
        }
    }

    // Abona (suma) un monto a la cuenta
    public void abonar(double monto) {
        saldo = saldo + monto;
    }

    // Devuelve el saldo de la cuenta
    public double obtenerSaldo() {
        return saldo;
    }
}

