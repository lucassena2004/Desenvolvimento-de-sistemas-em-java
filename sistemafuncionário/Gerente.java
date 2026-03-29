package sistemafuncionário;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author minec
 */
public class Gerente extends Funcionário {
    String departamento;

public Gerente(String nome, double salario, String departamento) {
    super(nome, salario);
    this.departamento = departamento;
}

@Override
public void exibirDados() {
    super.exibirDados();
    System.out.println("Departamento: " + departamento);
}
}
