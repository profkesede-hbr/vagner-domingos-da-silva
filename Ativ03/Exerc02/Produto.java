public class Produto {

    private String nome;
    private double preco;
    private int estoque;

    public Produto() {
        this.nome = "";
        this.preco = 0.0;
        this.estoque = 0;
    }

    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        setPreco(preco);
        this.estoque = Math.max(estoque, 0);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Erro de Validação: O preço do produto não pode ser negativo!");
        }
    }

    public int getEstoque() {
        return estoque;
    }

    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.estoque += quantidade;
            System.out.printf("%d unidades adicionadas ao estoque de '%s'.%n", quantidade, nome);
        } else {
            System.out.println("Erro: A quantidade adicionada deve ser maior que zero.");
        }
    }

    public boolean removerEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: Quantidade a ser removida deve ser maior que zero.");
            return false;
        }

        if (this.estoque >= quantidade) {
            this.estoque -= quantidade;
            System.out.printf("%d unidades removidas do estoque de '%s'.%n", quantidade, nome);
            return true;
        } else {
            System.out.printf("Erro: Estoque insuficiente de '%s'! Atual: %d, Solicitado: %d%n", nome, this.estoque, quantidade);
            return false;
        }
    }

    public void exibirProduto() {
        System.out.println("\n----------- DADOS DO PRODUTO -----------");
        System.out.println("Produto:  " + nome);
        System.out.printf("Preço:    R$ %.2f%n", preco);
        System.out.println("Estoque:  " + estoque + " unidades");
        System.out.println("----------------------------------------\n");
    }

    public static void main(String[] args) {
        System.out.println("=== Teste da Classe Produto (Encapsulamento) ===");
        Produto p = new Produto();
        p.setNome("Monitor Gamer 27\"");
        p.setPreco(1499.90);
        p.setPreco(-100.0); // Validação de erro

        p.adicionarEstoque(15);
        p.removerEstoque(5);
        p.removerEstoque(20); // Tentativa de remover mais que o estoque

        p.exibirProduto();
    }
}
