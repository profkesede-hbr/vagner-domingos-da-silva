public class CarrinhoDeCompras {

    /**
     * Versão 1: Soma direta de dois preços de produtos.
     */
    public double calcularTotal(double preco1, double preco2) {
        return Math.max(preco1, 0.0) + Math.max(preco2, 0.0);
    }

    /**
     * Versão 2: Soma de dois preços com aplicação de desconto percentual.
     */
    public double calcularTotal(double preco1, double preco2, double descontoPercentual) {
        double subtotal = calcularTotal(preco1, preco2);
        if (descontoPercentual <= 0) {
            return subtotal;
        }
        double desconto = subtotal * (descontoPercentual / 100.0);
        return subtotal - desconto;
    }

    /**
     * Versão 3: Soma para qualquer quantidade de itens através de varargs (double...).
     */
    public double calcularTotal(double... precos) {
        double total = 0.0;
        if (precos != null) {
            for (double p : precos) {
                if (p > 0) {
                    total += p;
                }
            }
        }
        return total;
    }
}
