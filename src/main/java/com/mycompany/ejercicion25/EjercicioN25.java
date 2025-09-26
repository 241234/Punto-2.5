/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicion25;

public class EjercicioN25 {

    public static void main(String[] args) {
    CuentaBancaria cuenta = new CuentaBancaria("Pedro","Pérez",123456789,Tipo.AHORROS);
    cuenta.imprimir();
    cuenta.setinteresMensual(0.05);
    cuenta.consignar(200000);
    cuenta.aplicarInteres();
    System.out.println("El saldo al final del mes es = " + cuenta.getsaldo());
    cuenta.consignar(300000);
    cuenta.aplicarInteres();
    System.out.println("El saldo al final del mes es = " + cuenta.getsaldo());
    cuenta.retirar(400000);
    }
}

