public class ContaBancaria {

    private String titular;
    private String numeroConta;
    private double saldo;

    // Construtor 1: Sem parâmetros (inicializa com valores padrão)
    public ContaBancaria() {
        this.titular = "Não informado";
        this.numeroConta = "00000-0";
        this.saldo = 0.0;
    }

    // Construtor 2: Recebe titular e número da conta (saldo padrão 0.0)
    public ContaBancaria(String titular, String numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
    }

    // Construtor 3: Recebe todos os atributos
    public ContaBancaria(String titular, String numeroConta, double saldo) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = (saldo >= 0) ? saldo : 0.0;
    }

    public void exibirDados() {
        System.out.println("  * Conta Bancária *  ");
        System.out.println("Titular:      " + this.titular);
        System.out.println("Número Conta: " + this.numeroConta);
        System.out.printf("Saldo:        R$ %.2f%n", this.saldo);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        System.out.println("=== Teste de Sobrecarga de Construtores (ContaBancaria) ===");
        
        ContaBancaria c1 = new ContaBancaria();
        ContaBancaria c2 = new ContaBancaria("João Medeiros", "12345-6");
        ContaBancaria c3 = new ContaBancaria("Vagner Domingos", "98765-4", 3500.75);

        c1.exibirDados();
        c2.exibirDados();
        c3.exibirDados();
    }
}
