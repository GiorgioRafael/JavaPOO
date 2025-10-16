package Modulo2;

public class IdadePessoa {

    private int idade;
    private String nome;

    public int getIdade(){
        return idade;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setIdade(int idade){
        this.idade = idade;
    }

    public void verificarIdade(){
        boolean maiorIdade = false;
        if(idade >= 18){
            System.out.println("e maior de idade");
        }
        else{
            System.out.println("nao e maior de idade");
        }
    }
}

