public class Emprestimo {

    private double valor;
    private double taxaJuros;
    private int prazoMeses;

    // Construtor 1: Recebe valor e prazo em meses, aplicando taxa de juros padrão de 1.5% ao mês
    public Emprestimo(double valor, int prazoMeses) {
        this.valor = (valor >= 0) ? valor : 0.0;
        this.taxaJuros = 1.5; // Taxa padrão
        this.prazoMeses = Math.max(prazoMeses, 1);
    }

    // Construtor 2: Recebe todos os atributos com taxa de juros personalizada
    public Emprestimo(double valor, double taxaJuros, int prazoMeses) {
        this.valor = (valor >= 0) ? valor : 0.0;
        this.taxaJuros = (taxaJuros >= 0) ? taxaJuros : 0.0;
        this.prazoMeses = Math.max(prazoMeses, 1);
    }

    public void exibirDados() {
        System.out.println("  * Empréstimo *  ");
        System.out.printf("Valor:          R$ %.2f%n", this.valor);
        System.out.printf("Taxa de Juros:  %.2f%% ao mês%n", this.taxaJuros);
        System.out.println("Prazo em Meses: " + this.prazoMeses);
        System.out.println("----------------------------------");
    }

    public static void main(String[] args) {
        System.out.println("=== Teste de Sobrecarga de Construtores (Emprestimo) ===");

        Emprestimo emp1 = new Emprestimo(10000.0, 12);       // Usa taxa padrão 1.5%
        Emprestimo emp2 = new Emprestimo(25000.0, 0.95, 24); // Usa taxa customizada 0.95%

        emp1.exibirDados();
        emp2.exibirDados();
    }
}
