public class ContaBancaria {

    private String titular;
    private String numeroConta;
    private double saldo;

    public ContaBancaria() {
        this.titular = "";
        this.numeroConta = "";
        this.saldo = 0.0;
    }

    public ContaBancaria(String titular, String numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
    }

    public ContaBancaria(String titular, String numeroConta, double saldoInicial) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = (saldoInicial >= 0) ? saldoInicial : 0.0;
    }

    // Getters e Setters com encapsulamento
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado com sucesso.%n", valor);
        } else {
            System.out.println("Erro: O valor de depósito deve ser positivo!");
        }
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor de saque deve ser positivo!");
            return false;
        }

        if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado com sucesso.%n", valor);
            return true;
        } else {
            System.out.printf("Erro: Saldo insuficiente! Saldo atual: R$ %.2f, tentativa de saque: R$ %.2f%n", this.saldo, valor);
            return false;
        }
    }

    public void exibirExtrato() {
        System.out.println("\n========== EXTRATO BANCÁRIO ==========");
        System.out.println("Titular: " + titular);
        System.out.println("Conta:   " + numeroConta);
        System.out.printf("Saldo:   R$ %.2f%n", saldo);
        System.out.println("======================================\n");
    }

    public static void main(String[] args) {
        System.out.println("=== Teste da Classe ContaBancaria (Encapsulamento) ===");
        ContaBancaria conta = new ContaBancaria("Vagner Domingos", "98765-4", 1000.0);

        conta.exibirExtrato();

        conta.depositar(500.0);
        conta.sacar(200.0);
        conta.sacar(2000.0); // Tentativa de saque com saldo insuficiente

        conta.exibirExtrato();
    }
}
