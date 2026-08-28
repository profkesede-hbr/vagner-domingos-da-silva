import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ProdutoPerecivel extends Produto {

    private String dataValidade; // Formato: dd/MM/yyyy

    public ProdutoPerecivel(String codigo, String nome, double preco, String dataValidade) {
        super(codigo, nome, preco);
        this.dataValidade = dataValidade;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }

    /**
     * Verifica se o produto está vencido comparando com a data atual informada no formato dd/MM/yyyy.
     */
    public boolean estaVencido(String dataAtualStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate validade = LocalDate.parse(this.dataValidade, formatter);
            LocalDate atual = LocalDate.parse(dataAtualStr, formatter);

            return atual.isAfter(validade);
        } catch (DateTimeParseException e) {
            System.out.println("Erro: Formato de data inválido! Use o padrão dd/MM/yyyy.");
            return false;
        }
    }
}
