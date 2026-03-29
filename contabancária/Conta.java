/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contabancária;

/**
 *
 * @author minec
 */
public class Conta {
   double saldo;

public Conta(double saldo) {
   this.saldo = saldo;
}

public void depositar(double valor) {
    saldo = saldo + valor;
    System.out.println("Depósito de " + valor + " realizado. Saldo: " + saldo);
}

public void sacar(double valor) {
    if (valor <= saldo) {
        saldo = saldo - valor;
        System.out.println("Saque de " + valor + " realizado. Saldo: " + saldo);
    } else {
        System.out.println("Saldo insuficiente!");
    }
}
}
