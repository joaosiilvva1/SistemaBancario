import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Conta> contas = new ArrayList<>();

    public void adicionarConta(Conta conta) {
        contas.add(conta);
        System.out.println(" Conta adicionada com sucesso!");
    }

    public void listarContas(){
        System.out.println("=== Contas do Banco ===");
        for (Conta c : contas) {
            c.imprimirExtrato();
        }
    }
}
