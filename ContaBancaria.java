package conta;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void deposito(double valor) {
        if (valor <= 0) {
            System.out.println("O valor de depósito deve ser positivo.");
            return;
        }
        this.saldo += valor;
        System.out.printf("Depósito de R$%.2f realizado com sucesso.\n", valor);
    }

    public void saque(double valor) {
        if (valor <= 0) {
            System.out.println("O valor de saque deve ser positivo.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Saldo insuficiente para este saque.");
            return;
        }
        this.saldo -= valor;
        System.out.printf("Saque de R$%.2f realizado com sucesso.\n", valor);
    }

    public void mostrarSaldo() {
        System.out.printf("Titular: %s | Saldo atual: R$%.2f\n", titular, saldo);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }
}