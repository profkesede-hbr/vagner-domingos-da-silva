public class ClienteVarejo {

    private String nome;
    private String cpf;

    // Construtor 1: Sem parâmetros (valores padrão)
    public ClienteVarejo() {
        this.nome = "Consumidor Final";
        this.cpf = "Não Informado";
    }

    // Construtor 2: Recebe nome e CPF
    public ClienteVarejo(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public void exibirDados() {
        System.out.println("  * Cliente Varejo *  ");
        System.out.println("Nome: " + this.nome);
        System.out.println("CPF:  " + this.cpf);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        System.out.println("=== Teste de Sobrecarga de Construtores (ClienteVarejo) ===");

        ClienteVarejo cli1 = new ClienteVarejo();
        ClienteVarejo cli2 = new ClienteVarejo("Vagner Domingos", "123.456.789-00");

        cli1.exibirDados();
        cli2.exibirDados();
    }
}
