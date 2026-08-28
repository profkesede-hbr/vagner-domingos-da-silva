public class Main {
    public static void main(String[] args) {
        System.out.println("=== Teste de Herança: Transacao e TransferenciaBancaria ===");

        TransferenciaBancaria pix = new TransferenciaBancaria(
                "TX-998877",
                1250.00,
                "28/08/2026",
                "Ag 0001 / CC 12345-6 (Vagner Domingos)",
                "Ag 0001 / CC 65432-1 (Fornecedor XYZ)"
        );

        System.out.println(pix.resumoTransferencia());
    }
}
