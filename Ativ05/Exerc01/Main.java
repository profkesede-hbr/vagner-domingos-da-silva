public class Main {
    public static void main(String[] args) {
        System.out.println("=== Teste de Herança: ContaBancaria e ContaCorrente ===");

        ContaCorrente cc = new ContaCorrente("Vagner Domingos", "11223-4", 500.0, 1000.0);

        System.out.println("Titular:          " + cc.getTitular());
        System.out.println("Conta:            " + cc.getNumeroConta());
        System.out.printf("Saldo Inicial:    R$ %.2f%n", cc.getSaldo());
        System.out.printf("Cheque Especial:  R$ %.2f%n", cc.getLimiteChequeEspecial());

        System.out.println("\n--- Operações ---");
        cc.sacarComChequeEspecial(300.0);  // Usa saldo próprio
        cc.sacarComChequeEspecial(600.0);  // Entra no cheque especial (saldo fica negativo: -400)
        cc.sacarComChequeEspecial(1000.0); // Tentativa além do limite disponível
    }
}
