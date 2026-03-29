/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contabancária;

/**
 *
 * @author minec
 */
public class ContaCorrente extends Conta {
    double limite;

public ContaCorrente(double saldo, double limite) {
    super(saldo);
    this.limite = limite;
}

@Override
public void sacar(double valor) {
    if (valor <= saldo + limite) {
        saldo = saldo - valor;
        System.out.println("Saque de " + valor + " realizado. Saldo: " + saldo);
    } else {
        System.out.println("Saque negado! Sem limite.");
}
}
    
}
