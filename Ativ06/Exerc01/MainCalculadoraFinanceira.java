public class MainCalculadoraFinanceira {
    public static void main(String[] args) {
        System.out.println("=== Teste de Polimorfismo / Sobrecarga de Métodos (CalculadoraFinanceira) ===");

        CalculadoraFinanceira calc = new CalculadoraFinanceira();

        // Versão 1: Capital: 1000.0, Taxa: 2.0%, Tempo: 6 meses
        double juros1 = calc.calcularJuros(1000.0, 2.0, 6);
        System.out.printf("Versão 1 (Capital: R$ 1000,00 | Taxa: 2.0%% | Tempo: 6 meses):  Juros = R$ %.2f%n", juros1);

        // Versão 2: Capital: 1000.0, Taxa: 2.0%, Tempo padrão: 12 meses
        double juros2 = calc.calcularJuros(1000.0, 2.0);
        System.out.printf("Versão 2 (Capital: R$ 1000,00 | Taxa: 2.0%% | Padrão: 12 meses): Juros = R$ %.2f%n", juros2);

        // Versão 3: Capital: 1000.0, Taxa padrão: 1.5%, Tempo padrão: 12 meses
        double juros3 = calc.calcularJuros(1000.0);
        System.out.printf("Versão 3 (Capital: R$ 1000,00 | Padrão 1.5%% | Padrão 12 meses): Juros = R$ %.2f%n", juros3);
    }
}
