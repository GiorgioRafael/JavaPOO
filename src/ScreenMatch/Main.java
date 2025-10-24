package ScreenMatch;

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
    }
}
