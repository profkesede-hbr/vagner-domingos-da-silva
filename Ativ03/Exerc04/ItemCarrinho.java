public class ItemCarrinho {

    private String produto;
    private int quantidade;
    private double precoUnitario;

    public ItemCarrinho() {
        this.produto = "";
        this.quantidade = 1;
        this.precoUnitario = 0.0;
    }

    public ItemCarrinho(String produto, int quantidade, double precoUnitario) {
        this.produto = produto;
        setQuantidade(quantidade);
        setPrecoUnitario(precoUnitario);
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 1) {
            this.quantidade = quantidade;
        } else {
            System.out.println("Erro de Validação: A quantidade deve ser no mínimo 1 unidade!");
        }
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        if (precoUnitario > 0) {
            this.precoUnitario = precoUnitario;
        } else {
            System.out.println("Erro de Validação: O preço unitário deve ser maior que zero!");
        }
    }

    public double calcularSubtotal() {
        return this.quantidade * this.precoUnitario;
    }

    public void exibirItem() {
        System.out.println("\n----------- ITEM DO CARRINHO -----------");
        System.out.println("Produto:        " + produto);
        System.out.println("Quantidade:     " + quantidade);
        System.out.printf("Preço Unitário: R$ %.2f%n", precoUnitario);
        System.out.printf("Subtotal:       R$ %.2f%n", calcularSubtotal());
        System.out.println("----------------------------------------\n");
    }

    public static void main(String[] args) {
        System.out.println("=== Teste da Classe ItemCarrinho (Encapsulamento) ===");
        ItemCarrinho item = new ItemCarrinho();

        item.setProduto("Teclado Mecânico RGB");
        item.setQuantidade(3);
        item.setPrecoUnitario(249.90);

        // Testes de validação
        item.setQuantidade(0);    // Erro
        item.setPrecoUnitario(-50.0); // Erro

        item.exibirItem();
    }
}
