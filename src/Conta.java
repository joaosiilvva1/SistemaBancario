import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    protected Cliente titular;
    protected double saldo;
    protected List<String> historico = new ArrayList<>();

    public Conta(Cliente titular) {
        this.titular = titular;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        saldo += valor;
        historico.add("Depósito: R$" + valor);
        System.out.println("Depósito de R$" + valor + " Realizado, Saldo atual: R$" + saldo);
    }

    public boolean sacar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
            historico.add("Saque de R$" + valor);
            System.out.println("Saque de R$" + valor + " Realizado. Saldo atual: R$ " + saldo);
            return true;
        } else {
            System.out.println(" Saldo insuficiente!");
            return false;
        }
    }

    public void transferir(Conta destino, double valor) {
        if (sacar(valor)) {
            destino.depositar(valor);
            historico.add("=== Hístorico de " + titular.getName() + " ===");
            for (String item : historico) {
                System.out.println(item);

            }
        }

    }

    public abstract void imprimirExtrato();

    public void imprimirHistorico() {
    }
}

