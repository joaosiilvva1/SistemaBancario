public class ContaCorrente extends Conta {
    private double limit;

    public ContaCorrente(Cliente titular, double limit){
        super(titular);
        this.limit = limit;

    }

    @Override
    public boolean sacar(double valor) {
        if (saldo + limit >= valor) {
            saldo -= valor;
            historico.add("Saque: R$" + valor);
            System.out.println("Saque de R$" + valor + " Realizado na conta corrente. Saldo atual: R$" + saldo);
            return true;
        }
        else {
            System.out.println("saldo + Limit insuficiente!");
            return false;
        }
    }

    @Override
    public void imprimirExtrato(){
        System.out.println("=== Extrato Conta Corrente ===");
        System.out.println("Titular " + titular.getName());
        System.out.println("Saldo: R$" + saldo);
        System.out.println("Limit: R$" + limit);
    }
}
