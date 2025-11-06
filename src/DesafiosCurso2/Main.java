package DesafiosCurso2;

import java.util.ArrayList;

//No método main da classe Principal, crie um ArrayList de Pessoa chamado listaDePessoas.
public class Main {
    public static void main(String[] args) {
        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();

        Pessoa pessoa1 = new Pessoa();
        Pessoa pessoa2 = new Pessoa();
        Pessoa pessoa3 = new Pessoa();

        pessoa1.setNome("Joao");
        pessoa2.setNome("Pedro");
        pessoa3.setNome("Carlos");

        listaDePessoas.add(pessoa1);
        listaDePessoas.add(pessoa2);
        listaDePessoas.add(pessoa3);

        System.out.println(listaDePessoas.size());
        System.out.println(listaDePessoas.get(0));

        System.out.println(listaDePessoas);
    }
}
