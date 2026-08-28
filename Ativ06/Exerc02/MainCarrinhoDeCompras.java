public class MainCarrinhoDeCompras {
    public static void main(String[] args) {
        System.out.println("=== Teste de Polimorfismo / Sobrecarga de Métodos (CarrinhoDeCompras) ===");

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

        // Versão 1: Dois produtos (R$ 150,00 e R$ 250,00)
        double total1 = carrinho.calcularTotal(150.00, 250.00);
        System.out.printf("Versão 1 (2 Produtos - R$ 150,00 + R$ 250,00):          R$ %.2f%n", total1);

        // Versão 2: Dois produtos com 10% de desconto
        double total2 = carrinho.calcularTotal(150.00, 250.00, 10.0);
        System.out.printf("Versão 2 (2 Produtos com 10%% de desconto):             R$ %.2f%n", total2);

        // Versão 3: Vários produtos com varargs
        double total3 = carrinho.calcularTotal(29.90, 89.90, 149.00, 12.50, 45.00);
        System.out.printf("Versão 3 (Varargs com 5 produtos):                      R$ %.2f%n", total3);
    }
}
