
package ex.pkg5;

class Programador extends Funcionario {
    private double valorHora;
    private int horasTrabalhadas;

    public Programador(String nome, double valorHora, int horasTrabalhadas) {
        super(nome);
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularSalario() {
        return valorHora * horasTrabalhadas;
    }
}
