public class Main {
    public static void main(String[] args) {
        System.out.println("=== Teste de Herança: Produto e ProdutoPerecivel ===");

        ProdutoPerecivel iogurte = new ProdutoPerecivel("LCT01", "Iogurte Natural 500g", 7.99, "15/08/2026");

        System.out.println("Código:           " + iogurte.getCodigo());
        System.out.println("Nome:             " + iogurte.getNome());
        System.out.printf("Preço:            R$ %.2f%n", iogurte.getPreco());
        System.out.println("Data de Validade: " + iogurte.getDataValidade());

        String dataHoje = "28/08/2026";
        String dataPassada = "10/08/2026";

        System.out.println("\n--- Checagem de Validade ---");
        System.out.println("Está vencido em " + dataPassada + "? " + (iogurte.estaVencido(dataPassada) ? "SIM (Vencido)" : "NÃO (Válido)"));
        System.out.println("Está vencido em " + dataHoje + "? " + (iogurte.estaVencido(dataHoje) ? "SIM (Vencido)" : "NÃO (Válido)"));
    }
}
