/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veículoscarga;

/**
 *
 * @author minec
 */
public class Caminhão extends Veículo{
    int numeroEixos;

public Caminhão(String marca, double capacidadeCarga, int numeroEixos) {
    super(marca, capacidadeCarga);
    this.numeroEixos = numeroEixos;
}

@Override
public void exibirInfo() {
    super.exibirInfo();
    System.out.println("Numero de Eixos: " + numeroEixos);
}
}
