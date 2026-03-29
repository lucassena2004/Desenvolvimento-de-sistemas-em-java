/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemafuncionário;

/**
 *
 * @author minec
 */
public class Funcionário {
    String nome;
    double salario;

public Funcionário(String nome, double salario) {
    this.nome = nome;
    this.salario = salario;
}

public void exibirDados() {
    System.out.println("Nome: " + nome);
    System.out.println("Salario: " + salario);
}
}
