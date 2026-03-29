/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package contabancária;

/**
 *
 * @author minec
 */
public class ContaBancária {

    /**
     * @param args the command line arguments
     */
public static void main(String[] args) {

    ContaCorrente conta = new ContaCorrente(900.00, 100.00);

    conta.sacar(1000.00);
    System.out.println("Saldo atual: " + conta.saldo);

    conta.sacar(100.00);
        
}    
}
