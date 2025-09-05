
package ex.pkg4;

class PagamentoCartaoCredito extends Pagamento {
    private static final double TAXA = 0.05;

    public PagamentoCartaoCredito(double valorBase) {
        super(valorBase);
    }

    @Override
    public double calcularValor() {
        return valorBase + (valorBase * TAXA);
    }
}
