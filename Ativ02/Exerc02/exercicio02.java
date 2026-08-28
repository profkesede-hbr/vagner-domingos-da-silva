import java.util.Scanner;

public class exercicio02 {

    /**
     * Valida se há estoque suficiente para atender a quantidade solicitada pelo cliente.
     */
    public static boolean validarEstoque(int qtdDisponivel, int qtdDesejada) {
        if (qtdDesejada <= 0) {
            return false;
        }
        return qtdDisponivel >= qtdDesejada;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Validação de Estoque (Varejo) ===");
        System.out.print("Digite a quantidade disponível em estoque: ");
        int estoque = scanner.nextInt();

        System.out.print("Digite a quantidade desejada pelo cliente: ");
        int desejada = scanner.nextInt();

        boolean disponivel = validarEstoque(estoque, desejada);

        if (disponivel) {
            System.out.println("Status: Estoque DISPONÍVEL para venda.");
            System.out.println("Estoque restante após venda: " + (estoque - desejada) + " unidades.");
        } else {
            System.out.println("Status: Estoque INDISPONÍVEL / INSUFICIENTE para a quantidade solicitada.");
        }

        scanner.close();
    }
}
