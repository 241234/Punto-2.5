/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicion25;

public class CuentaBancaria {
    String nombresTitular;
    String apellidosTitular;
    int númeroCuenta;
    Tipo tipoCuenta; 
    float saldo = 0;
    double interesMensual = 0;
    double interes = 0;

    CuentaBancaria(String nombresTitular, String apellidosTitular, int numeroCuenta, Tipo tipoCuenta) {
    this.nombresTitular = nombresTitular;
    this.apellidosTitular = apellidosTitular;
    this.númeroCuenta = numeroCuenta;
    this.tipoCuenta = tipoCuenta;
    }
    void setinteresMensual(double interesMensual) {
        this.interesMensual = interesMensual;
    }
    double getinteresMensual() {
        return interesMensual;
    }
    void setsaldo(float saldo) {
        this.saldo = saldo;
    }
    double getsaldo(){
        return saldo;
    }
    void aplicarInteres() {
        double interes = saldo * interesMensual;
        saldo += interes;
    }
    void imprimir() {
    System.out.println("Nombres del titular = " + nombresTitular);
    System.out.println("Apellidos del titular = " + apellidosTitular);
    System.out.println("Número de cuenta = " + númeroCuenta);
    System.out.println("Tipo de cuenta = " + tipoCuenta);
    System.out.println("Saldo = " + saldo);
    }
    void consultarSaldo() {
    System.out.println("El saldo actual es = " + saldo);
    }
    boolean consignar(int valor) {
    if (valor > 0) {
        saldo = saldo + valor; 
        System.out.println("Se ha consignado $" + valor + " en la cuenta. El nuevo saldo es $" + saldo);
        return true;
    }    
    else {
        System.out.println("El valor a consignar debe ser mayor que cero.");
        return false;
        }
    }
    boolean retirar(int valor) {
    if ((valor > 0) && (valor <= saldo)) {
        saldo = saldo - valor;
        System.out.println("Se ha retirado $" + valor + " en la cuenta. El nuevo saldo es $" + saldo);
        return true;
    } 
    else {
        System.out.println("El valor a retirar debe ser menor que el saldo actual.");
        return false;
        }
    }
    
}
