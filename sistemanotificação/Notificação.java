/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemanotificação;

/**
 *
 * @author minec
 */
public class Notificação {
    String destinatario;
    String mensagem;

public Notificação(String destinatario, String mensagem) {
    this.destinatario = destinatario;
    this.mensagem = mensagem;
}

public void enviar() {
    System.out.println("Enviando para " + destinatario + ": " + mensagem);
}
}
