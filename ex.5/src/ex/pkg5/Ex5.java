
package ex.pkg5;

public class Ex5 {

    public static void main(String[] args) {
        Funcionario f1 = new Gerente("Ana", 5000.0, 1500.0);
        Funcionario f2 = new Programador("Carlos", 50.0, 160);

        System.out.println("Funcionário: " + f1.getNome() + " , Salário: " + f1.calcularSalario());
        System.out.println("Funcionário: " + f2.getNome() + " , Salário: " + f2.calcularSalario());
    }
}
