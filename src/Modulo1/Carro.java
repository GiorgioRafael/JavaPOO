package Modulo1;

public class Carro {

    // atributos modelo, ano, cor e métodos para exibir a ficha técnica e calcular a idade do carro.
    String modelo;
    String cor;
    private int ano;

    void exibirFichaTecnica(){
        System.out.println("Modelo: " +modelo);
        System.out.println("Ano: " +ano);
        System.out.println("Cor: " +cor);
    }
    int getAno(){
        return ano;
    }
    void setAno(int anoset){
        ano = anoset;
    }
}
