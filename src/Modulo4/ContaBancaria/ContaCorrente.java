package Modulo4.ContaBancaria;

public class ContaCorrente extends ContaBancaria{
    public double cobrarTarifaMensal(double porcentagemTarifa){
        double saldoAposTarifa = (porcentagemTarifa / 100) * saldo;
        return saldoAposTarifa;
    }
}
