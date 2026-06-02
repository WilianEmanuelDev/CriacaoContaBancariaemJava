// Main.java
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Conta> contas = new ArrayList<>();

        // Criando contas
        contas.add(new ContaCorrente("Alice",  1001, 0));
        contas.add(new ContaCorrente("Bruno",  1002, 0));
        contas.add(new ContaPoupanca("Carla",  2001, 0));
        contas.add(new ContaPoupanca("Daniel", 2002, 0));

        // Operações em cada conta via polimorfismo
        for (Conta conta : contas) {
            System.out.println("\n========== Operações ==========");
            conta.exibirInformacoes();

            conta.depositar(500);

            // Saque válido para CC, inválido para CP (não é múltiplo de 10 → 75)
            System.out.println("Tentando sacar R$75...");
            conta.sacar(75);

            // Saque válido para ambos
            System.out.println("Tentando sacar R$200...");
            conta.sacar(200);

            conta.exibirInformacoes();
        }
    }
}