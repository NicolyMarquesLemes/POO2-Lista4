
package ex.pkg4;

class PagamentoBoleto extends Pagamento {
    private static final double DESCONTO = 0.02;

    public PagamentoBoleto(double valorBase) {
        super(valorBase);
    }

    @Override
    public double calcularValor() {
        return valorBase - (valorBase * DESCONTO);
    }
}
