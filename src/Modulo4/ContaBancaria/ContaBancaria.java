package Modulo4.ContaBancaria;

public class ContaBancaria {
    protected double saldo;

    public void sacar(double valorSacar){
        if((saldo -= valorSacar) <= 0){
            System.out.println("Saldo insuficiente.");
        } else{
            saldo-= valorSacar;
            System.out.println("Saque feito com sucesso. \nNovo saldo: "+saldo);
        }
    }

    public void depositar(double valorDepositar){
        saldo += valorDepositar;
        System.out.println("Novo saldo: "+saldo);
    }

    public double consultarSaldo(){
        return saldo;
    }

    public double getSaldo() {
        return saldo;
    }
}
