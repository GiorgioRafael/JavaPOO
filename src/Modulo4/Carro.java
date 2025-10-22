
package Modulo4;

// Crie uma classe Carro com métodos para representar um modelo específico ao longo de três anos. Implemente métodos para
// definir o nome do modelo, os preços médios para cada ano, e calcular e exibir o menor e o maior preço.
// Adicione uma subclasse ModeloCarro para criar instâncias específicas, utilizando-a na classe principal
// para definir preços e mostrar informações.

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class Carro {
    private String modelo;
    private String nome;
    private BigDecimal[] precos;


    DecimalFormat precoDinheiro = new DecimalFormat("#.##");

    public BigDecimal getPrecoMedio() {
        if(precos == null){
            System.out.println("Declare primeiramente os precos. \n retornando 0");
            return BigDecimal.valueOf(0);
        }
        BigDecimal precoMedio = BigDecimal.ZERO;
        precoMedio = precoMedio.add(precos[0]);
        precoMedio = precoMedio.add(precos[1]);
        precoMedio = precoMedio.add(precos[2]);

        BigDecimal media = precoMedio.divide(BigDecimal.valueOf(3),2);
        return media;
    }
    public String getModelo(){
        return modelo;
    }
    public String getNome(){
        return nome;
    }
    public BigDecimal[] getPrecos(){
        return precos;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPrecos(double preco0, double preco1, double preco2){

        this.precos = new BigDecimal[3];
        this.precos[0] = BigDecimal.valueOf(preco0);
        this.precos[1] = BigDecimal.valueOf(preco1);
        this.precos[2] = BigDecimal.valueOf(preco2);
    }

}
