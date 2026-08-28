import java.util.Scanner;

public class exercicio03 {

    /**
     * Calcula o total da compra baseado na forma de pagamento:
     * - DEBITO ou PIX: valor original (sem acréscimo)
     * - CREDITO: acréscimo de 2% (taxa de operação)
     * - Outra forma: retorna -1 (inválida)
     */
    public static double calcularTotal(String formaPagamento, double valorCompra) {
        if (formaPagamento == null || valorCompra < 0) {
            return -1;
        }

        String forma = formaPagamento.trim().toUpperCase();

        switch (forma) {
            case "DEBITO":
            case "DÉBITO":
            case "PIX":
                return valorCompra;
            case "CREDITO":
            case "CRÉDITO":
                return valorCompra * 1.02; // Acréscimo de 2%
            default:
                return -1; // Forma inválida
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Cálculo de Total por Forma de Pagamento ===");
        System.out.print("Digite o valor da compra (R$): ");
        double valor = scanner.nextDouble();

        System.out.print("Digite a forma de pagamento (PIX, DEBITO ou CREDITO): ");
        String forma = scanner.next();

        double total = calcularTotal(forma, valor);

        if (total == -1) {
            System.out.println("Erro: Forma de pagamento inválida ou valor incorreto!");
        } else {
            System.out.printf("Forma de Pagamento: %s%n", forma.toUpperCase());
            System.out.printf("Valor Final a Pagar: R$ %.2f%n", total);
        }

        scanner.close();
    }
}
