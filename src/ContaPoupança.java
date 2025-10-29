public class ContaPoupança extends Conta {
    private double taxaRedimento = 0.0; // taxa de 1% ao mês

    public ContaPoupança(Cliente titular) {
        super(titular);
    }

    public void renderJuros() {
        double juros = saldo + taxaRedimento;
        saldo += juros;
        historico.add("Rendimento: R$" + juros);
        System.out.println("Rendimento aplicado! Saldo atual: R$" + saldo);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança === ");
        System.out.println("Titular " + titular.getName());
        System.out.println("Saldo: R$" + saldo);

    }
}