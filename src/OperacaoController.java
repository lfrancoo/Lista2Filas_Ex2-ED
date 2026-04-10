import br.edu.fateczl.filagenerica.Fila;


public class OperacaoController {

    public void caixa(Fila<Cliente> fila) throws Exception {

        while (!fila.isEmpty()) {

            Cliente c = fila.remove();

            float total = c.getQuantidadePecas() * c.getValorPecas();

            System.out.printf("Cliente: %s | Total: R$ %.2f\n",
                    c.getNome(), total);
        }
    }
}