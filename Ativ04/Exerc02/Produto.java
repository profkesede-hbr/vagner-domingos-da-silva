public class Produto {

    private String codigo;
    private String nome;
    private double preco;

    // Construtor 1: Sem parâmetros (valores padrão)
    public Produto() {
        this.codigo = "SEM_COD";
        this.nome = "Produto Não Informado";
        this.preco = 0.0;
    }

    // Construtor 2: Recebe código e nome (preço zero padrão)
    public Produto(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = 0.0;
    }

    // Construtor 3: Recebe todos os atributos
    public Produto(String codigo, String nome, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = (preco >= 0) ? preco : 0.0;
    }

    public void exibirDados() {
        System.out.println("  * Produto *  ");
        System.out.println("Código: " + this.codigo);
        System.out.println("Nome:   " + this.nome);
        System.out.printf("Preço:  R$ %.2f%n", this.preco);
        System.out.println("---------------");
    }

    public static void main(String[] args) {
        System.out.println("=== Teste de Sobrecarga de Construtores (Produto) ===");

        Produto p1 = new Produto();
        Produto p2 = new Produto("PRD001", "Café Gourmet 500g");
        Produto p3 = new Produto("PRD002", "Cafeteira Express", 349.90);

        p1.exibirDados();
        p2.exibirDados();
        p3.exibirDados();
    }
}
