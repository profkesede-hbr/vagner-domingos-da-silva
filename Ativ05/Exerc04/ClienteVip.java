public class ClienteVip extends Cliente {

    private int nivel;
    private double descontoPercentual;

    public ClienteVip(String nome, String cpf, int nivel, double descontoPercentual) {
        super(nome, cpf);
        this.nivel = nivel;
        this.descontoPercentual = (descontoPercentual >= 0) ? descontoPercentual : 0.0;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public double getDescontoPercentual() {
        return descontoPercentual;
    }

    public void setDescontoPercentual(double descontoPercentual) {
        this.descontoPercentual = (descontoPercentual >= 0) ? descontoPercentual : 0.0;
    }

    /**
     * Calcula o preço do produto após aplicar o desconto percentual do Cliente VIP.
     */
    public double calcularPrecoComDesconto(double preco) {
        if (preco <= 0) {
            return 0.0;
        }
        double valorDesconto = preco * (this.descontoPercentual / 100.0);
        return preco - valorDesconto;
    }
}
