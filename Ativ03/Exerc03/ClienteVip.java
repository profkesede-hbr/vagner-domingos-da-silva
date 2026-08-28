public class ClienteVip {

    private String nome;
    private String cpf;
    private double limiteCredito;

    public ClienteVip() {
        this.nome = "";
        this.cpf = "";
        this.limiteCredito = 1000.0;
    }

    public ClienteVip(String nome, String cpf, double limiteCredito) {
        this.nome = nome;
        this.cpf = cpf;
        setLimiteCredito(limiteCredito);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    /**
     * Valida se o limite de crédito está entre R$ 1.000,00 e R$ 100.000,00.
     */
    public void setLimiteCredito(double limiteCredito) {
        if (limiteCredito >= 1000.0 && limiteCredito <= 100000.0) {
            this.limiteCredito = limiteCredito;
        } else {
            System.out.printf("Erro de Validação: O limite de crédito (R$ %.2f) deve estar entre R$ 1.000,00 e R$ 100.000,00!%n", limiteCredito);
        }
    }

    public void exibirCliente() {
        System.out.println("\n============ CLIENTE VIP ============");
        System.out.println("Nome:              " + nome);
        System.out.println("CPF:               " + cpf);
        System.out.printf("Limite de Crédito: R$ %.2f%n", limiteCredito);
        System.out.println("=====================================\n");
    }

    public static void main(String[] args) {
        System.out.println("=== Teste da Classe ClienteVip (Encapsulamento) ===");
        ClienteVip cliente = new ClienteVip();
        cliente.setNome("Vagner Domingos da Silva");
        cliente.setCpf("123.456.789-00");

        // Testes de validação
        cliente.setLimiteCredito(500.0);    // Erro: abaixo de 1000
        cliente.setLimiteCredito(150000.0); // Erro: acima de 100000
        cliente.setLimiteCredito(25000.0);  // Sucesso

        cliente.exibirCliente();
    }
}
