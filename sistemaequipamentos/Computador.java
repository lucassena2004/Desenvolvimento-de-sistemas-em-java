/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaequipamentos;

/**
 *
 * @author Admin
 */
public class Computador extends Equipamento {
    
    String processador;
    int ano;
    
public Computador (String nome, String modelo, String processador, int ano){
    super(nome, modelo);
    this.processador = processador;
    this.ano = ano;
}
    @Override
    public void info(){
        System.out.println("--Computador--");
        System.out.println("Nome: " + this.nome);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Processador: " + this.processador);
        System.out.println("Ano: " + this.ano);
    
}
}
