public class ContaCorrente extends ContaBancaria {

    private double limiteChequeEspecial;

    public ContaCorrente(String titular, String numeroConta, double saldo, double limiteChequeEspecial) {
        super(titular, numeroConta, saldo);
        this.limiteChequeEspecial = (limiteChequeEspecial >= 0) ? limiteChequeEspecial : 0.0;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    /**
     * Realiza saque utilizando o saldo próprio e, se necessário, o limite de cheque especial.
     */
    public boolean sacarComChequeEspecial(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: Valor do saque deve ser positivo!");
            return false;
        }

        double saldoDisponivel = getSaldo() + limiteChequeEspecial;

        if (valor <= saldoDisponivel) {
            setSaldo(getSaldo() - valor);
            System.out.printf("Saque com Cheque Especial de R$ %.2f realizado com sucesso! Saldo restante: R$ %.2f%n", valor, getSaldo());
            return true;
        } else {
            System.out.printf("Erro: Saldo e limite insuficientes! Total disponível: R$ %.2f, Saque solicitado: R$ %.2f%n", saldoDisponivel, valor);
            return false;
        }
    }
}
