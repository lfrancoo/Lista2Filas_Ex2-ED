import java.util.Random;
import br.edu.fateczl.filagenerica.Fila;

public class Principal {

    public static void main(String[] args) throws Exception {

        Fila<Cliente> fila = new Fila<>();
        Random rand = new Random();

        for (int i = 1; i <= 20; i++) {

            String nome = "Cliente" + i;
            int quantidade = rand.nextInt(31) + 20;
            float valor = 5 + rand.nextFloat() * 95;

            Cliente c = new Cliente(nome, quantidade, valor);

            fila.insert(c);
        }

        OperacaoController op = new OperacaoController();
        op.caixa(fila);
    }
}
