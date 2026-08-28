public class CalculadoraFinanceira {

    /**
     * Versão 1: Recebe capital, taxa mensal (%) e tempo em meses.
     * Fórmula do juros simples: J = (C * i * t) / 100
     */
    public double calcularJuros(double capital, double taxaMensal, int tempoMeses) {
        if (capital <= 0 || taxaMensal < 0 || tempoMeses <= 0) {
            return 0.0;
        }
        return (capital * taxaMensal * tempoMeses) / 100.0;
    }

    /**
     * Versão 2: Recebe apenas capital e taxa mensal, assumindo tempo padrão de 12 meses.
     */
    public double calcularJuros(double capital, double taxaMensal) {
        return calcularJuros(capital, taxaMensal, 12);
    }

    /**
     * Versão 3: Recebe apenas o capital, assumindo taxa padrão de 1.5% ao mês e tempo padrão de 12 meses.
     */
    public double calcularJuros(double capital) {
        return calcularJuros(capital, 1.5, 12);
    }
}
