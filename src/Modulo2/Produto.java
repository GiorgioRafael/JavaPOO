package Modulo2;

public class Produto {

    private String ator;
    private String nome;
    private double preco;

    public String getAtor(){
        return ator;
    }

    public String getNome(){
        return nome;
    }

    public double getPreco(){
        return preco;
    }

    public void setAtor(String ator){
        this.ator = ator;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setPreco(double preco){
        this.preco = preco;
    }

    public void aplicarDesconto(double valor){
        double desconto = (valor/100) * preco;
        preco -= desconto;
    }
}
