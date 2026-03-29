/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaanimal;

/**
 *
 * @author Admin
 */
public class Arara extends Animal {

    public Arara(String nome, int idade, String habitat) {
        super(nome, idade, habitat);
        
    }
    
        @Override
    public void emitirSom() {
        System.out.println("Ahaa");
    }
    @Override
    public void Info() {

        System.out.println("Sistema do Zoologico:");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Habitat: " + this.habitat);
    }
}

