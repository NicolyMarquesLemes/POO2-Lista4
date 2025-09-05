
package ex.pkg4;

public class Ex4 {

    public static void main(String[] args) {
        Pagamento pagamento1 = new PagamentoCartaoCredito(1000.0);
        Pagamento pagamento2 = new PagamentoBoleto(1000.0);

        System.out.println("Pagamento com Cartão de Crédito: R$ " + pagamento1.calcularValor());
        System.out.println("Pagamento com Boleto: R$ " + pagamento2.calcularValor());
    }
}
