public class ContaCorrente extends Conta {

    public ContaCorrente(String titular, int numero, double saldo) {
        super(titular, numero, saldo);
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else if (valor > getSaldo()) {
            System.out.println("Saldo insuficiente para saque de R$" + valor);
        } else {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque de R$" + valor + " realizado na Conta Corrente.");
        }
    }
}