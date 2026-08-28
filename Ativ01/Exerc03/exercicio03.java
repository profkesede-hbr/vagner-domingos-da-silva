import java.util.Scanner;

public class exercicio03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Cálculo e Classificação de IMC ===");
        System.out.print("Digite seu peso em kg (ex: 75.5): ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura em metros (ex: 1.75): ");
        double altura = scanner.nextDouble();

        if (altura <= 0 || peso <= 0) {
            System.out.println("Valores de peso e altura devem ser maiores que zero.");
            scanner.close();
            return;
        }

        double imc = peso / (altura * altura);
        System.out.printf("Seu IMC é: %.2f%n", imc);

        if (imc < 18.5) {
            System.out.println("Classificação: Abaixo do peso (Magreza)");
        } else if (imc < 25.0) {
            System.out.println("Classificação: Peso normal (Eutrofia)");
        } else if (imc < 30.0) {
            System.out.println("Classificação: Sobrepeso");
        } else if (imc < 35.0) {
            System.out.println("Classificação: Obesidade Grau 1");
        } else if (imc < 40.0) {
            System.out.println("Classificação: Obesidade Grau 2");
        } else {
            System.out.println("Classificação: Obesidade Grau 3 (Grave / Mórbida)");
        }

        scanner.close();
    }
}
