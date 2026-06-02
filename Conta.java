public abstract class Conta {
    private final String titular;
    private final int numero;
    private double saldo;

    public Conta(String titular, int numero, double saldo) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public abstract void sacar(double valor);

    public void exibirInformacoes() {
        System.out.println("----------------------------");
        System.out.println("Titular : " + titular);
        System.out.println("Número  : " + numero);
        System.out.println("Saldo   : R$" + String.format("%.2f", saldo));
        System.out.println("----------------------------");
    }

    // Getters e Setters
    public String getTitular() { return titular; }
    public int getNumero()     { return numero; }
    public double getSaldo()   { return saldo; }

    protected void setSaldo(double saldo) { this.saldo = saldo; }
}