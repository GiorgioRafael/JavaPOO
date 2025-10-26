package Desafio4;

public class Produto implements Vendavel{
    int quantidadeDeVendas;
    double descontoEmPorcentagem;
    double preco;

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setQuantidadeDeVendas(int quantidadeDeVendas) {
        this.quantidadeDeVendas = quantidadeDeVendas;
    }


    @Override
    public double calculaPrecoFinal() {
        if(this.quantidadeDeVendas >= 50 && this.quantidadeDeVendas <=99){
            descontoEmPorcentagem = 5;
        } else if(this.quantidadeDeVendas >= 100 && this.quantidadeDeVendas <=149) {
            descontoEmPorcentagem = 10;
        } else if (this.quantidadeDeVendas >= 150) {
            descontoEmPorcentagem = 20;
        } else {
            descontoEmPorcentagem = 0;
        }

        return this.preco - (this.preco*descontoEmPorcentagem)/100;

    }
}
