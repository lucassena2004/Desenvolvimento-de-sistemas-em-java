/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemausuarios;

/**
 *
 * @author minec
 */
public class SistemaUsuarios {

    /**
     * @param args the command line arguments
     */
public static void main(String[] args) {
        
    Usuarios user1 = new Usuarios("Lucas", "1234", "2", true);

    user1.info();
    System.out.println("---");
    
    user1.autenticar("1234"); //liberado
    System.out.println("---");

    user1.autenticar("5678"); //bloqueado
}
}
