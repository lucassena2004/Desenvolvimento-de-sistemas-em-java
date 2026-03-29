/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemapagamentos;

/**
 *
 * @author Admin
 */
public class SistemaPagamentos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        PagamentoCartao pagamento = new PagamentoCartao(150.00, 123456789);

        pagamento.exibirStatus();
        pagamento.processarPagamento();
        pagamento.exibirStatus(); 
        
    }
}
