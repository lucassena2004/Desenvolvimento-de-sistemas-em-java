/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemanotificação;

/**
 *
 * @author minec
 */
public class SistemaNotificação {

    public static void main(String[] args) {
        
        Email email = new Email("joao@email.com", "Aviso!");
        email.enviar();

        // Já passamos a mensagem com no máximo 160 caracteres
        SMS sms = new SMS("11987654321", "Ola, Joao, boa tarde!");
        sms.enviar();
}
}
