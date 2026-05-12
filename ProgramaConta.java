public class ProgramaConta {
    public static void main(String[] args) {
        // --- QUESTÃO 2: Instanciação e Operações ---
        // Instancia a classe Conta
        Conta minhaConta = new Conta();

        // Atribui valores usando os métodos set
        minhaConta.setNumero(9876);
        minhaConta.setTitular("Mariana Souza");

        // Deposita um valor na conta
        minhaConta.depositar(1000.00);

        // Saque um valor da conta chamando o método sacar()
        minhaConta.sacar(350.00);


        // QUESTÃO 3: Impressão dos Dados ---
        System.out.println("----- DADOS DA CONTA -----");
        System.out.println("Número: " + minhaConta.getNumero());
        System.out.println("Titular: " + minhaConta.getTitular());
        System.out.println("Saldo: R$ " + minhaConta.getSaldo());
    }
}
