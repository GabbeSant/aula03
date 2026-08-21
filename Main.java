package conta;

public class Main {
    public static void main(String[] args) {
        ContaBancaria p1 = new ContaBancaria("Garibas", 1299.0);

        p1.deposito(100.0);
        p1.saque(10.0);
        p1.mostrarSaldo();
    }
}