import java.util.Scanner;

public class exercicio04 {

    /**
     * Exibe o detalhamento de parcelamento com incidência progressiva de juros (1% ao mês).
     */
    public static void exibirParcelas(double valorTotal, int numeroParcelas) {
        if (numeroParcelas <= 0 || valorTotal <= 0) {
            System.out.println("Valor total e número de parcelas devem ser maiores que zero.");
            return;
        }

        double baseParcela = valorTotal / numeroParcelas;
        double valorCorrente = baseParcela;
        double somaParcelas = 0.0;

        System.out.println("----------------------------------------");
        System.out.printf("Valor à Vista: R$ %.2f | Parcelas: %d%n", valorTotal, numeroParcelas);
        System.out.println("----------------------------------------");

        for (int i = 1; i <= numeroParcelas; i++) {
            valorCorrente = valorCorrente * 1.01; // Ajuste/juros de 1%
            somaParcelas += valorCorrente;
            System.out.printf("Parcela %02d: R$ %.2f%n", i, valorCorrente);
        }

        System.out.println("----------------------------------------");
        System.out.printf("Total a Prazo com Juros: R$ %.2f%n", somaParcelas);
        System.out.printf("Diferença em Juros: R$ %.2f%n", (somaParcelas - valorTotal));
        System.out.println("----------------------------------------");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Simulação de Parcelamento no Varejo ===");
        System.out.print("Digite o valor total da compra (R$): ");
        double total = scanner.nextDouble();

        System.out.print("Digite a quantidade de parcelas desejadas: ");
        int parcelas = scanner.nextInt();

        exibirParcelas(total, parcelas);

        scanner.close();
    }
}
