/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabiblioteca;

/**
 *
 * @author minec
 */
public class Livro extends ItemBiblioteca{
    int numPaginas;
    
public Livro(String titulo, String autor, int numPaginas) {
    super(titulo, autor);
    this.numPaginas = numPaginas;
}

@Override
public void exibirDetalhes() {
    super.exibirDetalhes();
    System.out.println("Numero de paginas: " + numPaginas);
    }
}
