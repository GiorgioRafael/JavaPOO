package DesafiosCurso2.Modulo2;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Bolacha", 10.00, 10);
        Produto produto2 = new Produto("Bolacha2", 11.00, 10);
        Produto produto3 = new Produto("Bolacha3", 10.50, 10);

        ArrayList<Produto> listaProdutos = new ArrayList<>();
        listaProdutos.add(produto1);
        listaProdutos.add(produto2);
        listaProdutos.add(produto3);
        //System.out.println(listaProdutos);
        ProdutoPerecivel queijo = new ProdutoPerecivel("queijo do reino", 15.00, 2, "07/11/2025");
        System.out.println(queijo.toString());
    }



}
