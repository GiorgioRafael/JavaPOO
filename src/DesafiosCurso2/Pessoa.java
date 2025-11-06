package DesafiosCurso2;
//Crie uma classe Pessoa com atributos como nome, idade, e um método toString que represente esses atributos.
public class Pessoa {
    private int idade;
    private String nome;
    private String sobrenome;

    @Override
    public String toString() {
        return "Nome: "+ nome+ (sobrenome==null ? "":" "+sobrenome) + "\n Idade: "+ idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
