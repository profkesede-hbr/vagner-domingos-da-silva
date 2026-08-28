import java.util.Scanner;

public class exercicio01 {

    /**
     * Calcula o valor final da compra aplicando desconto progressivo do setor de varejo.
     * - Menor que R$ 100,00: 5% de desconto
     * - De R$ 100,00 a R$ 499,99: 10% de desconto
     * - A partir de R$ 500,00: 15% de desconto
     */
    public static double calcularDesconto(double valorDaCompra) {
        if (valorDaCompra < 0) {
            return 0;
        }

        if (valorDaCompra < 100.0) {
            return valorDaCompra * 0.95; // 5% de desconto
        } else if (valorDaCompra < 500.0) {
            return valorDaCompra * 0.90; // 10% de desconto
        } else {
            return valorDaCompra * 0.85; // 15% de desconto
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Cálculo de Desconto Progressivo (Varejo) ===");
        System.out.print("Digite o valor bruto da compra (R$): ");
        double valorBruto = scanner.nextDouble();

        double valorFinal = calcularDesconto(valorBruto);
        double economia = valorBruto - valorFinal;

        System.out.printf("Valor Bruto: R$ %.2f%n", valorBruto);
        System.out.printf("Economia / Desconto: R$ %.2f%n", economia);
        System.out.printf("Valor Final com Desconto: R$ %.2f%n", valorFinal);

        scanner.close();
    }
}
