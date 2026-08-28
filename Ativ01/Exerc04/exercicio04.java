import java.util.Scanner;

public class exercicio04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Comparação de Valor em Relação à Média ===");
        System.out.print("Digite o valor: ");
        double valor = scanner.nextDouble();

        System.out.print("Digite a média de referência: ");
        double media = scanner.nextDouble();

        double diferenca = valor - media;

        if (diferenca > 0) {
            System.out.printf("O valor %.2f está %.2f ACIMA da média (%.2f).%n", valor, diferenca, media);
        } else if (diferenca < 0) {
            System.out.printf("O valor %.2f está %.2f ABAIXO da média (%.2f).%n", valor, Math.abs(diferenca), media);
        } else {
            System.out.printf("O valor %.2f é EXATAMENTE IGUAL à média (distância zero).%n", valor);
        }

        scanner.close();
    }
}
