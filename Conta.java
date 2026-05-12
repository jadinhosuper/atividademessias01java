public class Conta {
    // Atributos privados conforme o diagrama
    private int numero;
    private String titular;
    private double saldo;

    // Métodos de Acesso (Acessam)
    public int getNumero() {
        return this.numero;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    // Métodos Modificadores (Alteram)
    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    // Métodos de Operação (Alteram o valor do atributo saldo)
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
        }
    }
}
