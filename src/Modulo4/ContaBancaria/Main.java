package Modulo4.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria();
        minhaConta.depositar(1500.00);
        minhaConta.depositar(120);
        System.out.println(minhaConta.getSaldo());
    }
}
