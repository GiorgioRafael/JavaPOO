package Desafio4;

public class ProdutoFisico implements Calculavel{
    @Override
    public double calculaPrecoFinal(double preco){
        //produto fisico nao tem taxa
        return preco;
    }

    @Override
    public double calcularPrecoFinal(double preco) {
        return 0;
    }

}
