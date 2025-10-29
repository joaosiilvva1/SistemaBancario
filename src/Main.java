public class Main {
    public static void main(String[] args) {
        Cliente Joao = new Cliente("João Vitor", "123.456.789-10");
        Cliente Maria = new Cliente("Maria Silva", "132.465.798-01");

        Conta ccJoao = new ContaCorrente(Joao, 500);
        Conta cpMaria = new ContaPoupança(Maria);

        Banco banco = new Banco();
        banco.adicionarConta(ccJoao);
        banco.adicionarConta(cpMaria);


        ccJoao.depositar(1000);
        ccJoao.sacar(200);
        ccJoao.transferir(cpMaria, 300);
        ccJoao.imprimirExtrato();
        ccJoao.imprimirHistorico();

        cpMaria.depositar(500);
        ((ContaPoupança)cpMaria).renderJuros();
        cpMaria.imprimirExtrato();
        cpMaria.imprimirHistorico();

        banco.listarContas();


    }
}
