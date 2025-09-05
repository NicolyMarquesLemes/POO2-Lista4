
package ex.pkg3;

public class Ex3 {

    public static void main(String[] args) {
     ContaBancaria conta1 = new ContaCorrente(500.0, 200.0);
        ContaBancaria conta2 = new ContaPoupanca(300.0);

        conta1.depositar(100.0);
        conta1.sacar(700.0);
        System.out.println("Saldo Conta Corrente: " + conta1.getSaldo());

        System.out.println("-----------");

        conta2.depositar(50.0);
        conta2.sacar(400.0);
        System.out.println("Saldo Poupança: " + conta2.getSaldo());
    }
}