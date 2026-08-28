public class Main {
    public static void main(String[] args) {
        System.out.println("=== Teste de Herança: Cliente e ClienteVip ===");

        ClienteVip vip = new ClienteVip("Vagner Domingos", "123.456.789-00", 3, 20.0);

        System.out.println("Nome:                 " + vip.getNome());
        System.out.println("CPF:                  " + vip.getCpf());
        System.out.println("Nível VIP:            " + vip.getNivel());
        System.out.printf("Desconto Especial:    %.1f%%%n", vip.getDescontoPercentual());

        double precoOriginal = 500.00;
        double precoComDesconto = vip.calcularPrecoComDesconto(precoOriginal);

        System.out.printf("Preço Original:       R$ %.2f%n", precoOriginal);
        System.out.printf("Preço com Desconto:   R$ %.2f%n", precoComDesconto);
        System.out.printf("Economia Total:       R$ %.2f%n", (precoOriginal - precoComDesconto));
    }
}
