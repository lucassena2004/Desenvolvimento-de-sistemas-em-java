/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaanimal;

/**
 *
 * @author Admin
 */
public class Animal {
     String nome;
     int idade;
     String habitat;
     
public Animal (String nome, int idade, String habitat){
    
    this.nome = nome;
    this.idade = idade;
    this.habitat = habitat;
    
}

    public void emitirSom(){
        System.out.println();
        }
    public void Info(){
        
        System.out.println("Sistema do Zoologico:");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Habitat: " + this.habitat);
    }
}
