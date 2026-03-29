/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemapagamentos;

/**
 *
 * @author Admin
 */
public class PagamentoCartao extends Pagamento{
    
    int numeroCartao;
    
public PagamentoCartao (double valor, int numeroCartao) {
    super (valor);
    this.numeroCartao = numeroCartao;
}

@Override
public void processarPagamento() {
    this.status = "CONCLUIDO";
        int ultimos4 = numeroCartao % 10000;
        System.out.println("Pagamento processado... Ultimos 4 digitos: " + ultimos4);
}
}
