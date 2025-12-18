import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Venda {

    private Produto produto;   // produto vendido
    private int quantidade;    // quantidade vendida

    public double getValorTotal() {
        return quantidade * produto.getPreecing();
    }
}
