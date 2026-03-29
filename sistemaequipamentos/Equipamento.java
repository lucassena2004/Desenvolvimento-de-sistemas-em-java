/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaequipamentos;

/**
 *
 * @author Admin
 */
public class Equipamento {
    
     String nome;
     String modelo;


public Equipamento (String nome, String modelo){
    
        this.nome = nome;
        this.modelo = modelo;
                
}

public void info(){
    System.out.println("--Equipamento--");
    System.out.println("Nome: " + this.nome);
    System.out.println("Modelo: " + this.modelo);
}
}