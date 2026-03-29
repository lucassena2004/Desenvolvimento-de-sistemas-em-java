/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemausuarios;

/**
 *
 * @author minec
 */
public class Usuarios {
    String login;
    String senha;
    String nivelAcesso;
    boolean status;

public Usuarios(String login, String senha, String nivelAcesso, boolean status) {
    this.login = login;
    this.senha = senha;
    this.nivelAcesso = nivelAcesso;
    this.status = status;
}
public void info(){
    System.out.println("--informacoes do Usuario--");
    System.out.println("Login: " + login);
    System.out.println("Senha: " + senha);
    System.out.println("Nivel acesso: " + nivelAcesso);
}

public void autenticar(String senhaInformada){
    
    if ((senhaInformada.equals(senha)) && (status == true)) {
        System.out.println("Usuario Liberado");
        System.out.println("Usuario Ativo");
    } else {
        System.out.println("Usuario Bloqueado");
        System.out.println("Usuario Inativo");
    }
}
}
