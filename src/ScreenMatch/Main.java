package ScreenMatch;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Filme homemAranha = new Filme();

        homemAranha.setNome("Homem aranha");
        homemAranha.setAnoDeLancamento(2003);
        homemAranha.setDuracaoEmMinutos(99);
        homemAranha.avaliaFilme(9);
        homemAranha.avaliaFilme(9);

        FiltroRecomendacao filtroRecomendacao = new FiltroRecomendacao();
        filtroRecomendacao.Filtrar(homemAranha);


        var filmeDoPaulo = new Filme();
        filmeDoPaulo.setDuracaoEmMinutos(200);
        filmeDoPaulo.setNome("Dogville");
        filmeDoPaulo.setAnoDeLancamento(2003);
        filmeDoPaulo.avaliar(10);

        ArrayList<Filme> listaDeFilmes = new ArrayList<>();
        listaDeFilmes.add(filmeDoPaulo);
        listaDeFilmes.add(homemAranha);
        System.out.println(listaDeFilmes);
        System.out.println("Primeiro filme: " + listaDeFilmes.get(0).toString());
    }
}
