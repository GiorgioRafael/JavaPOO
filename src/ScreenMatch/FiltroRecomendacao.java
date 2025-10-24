package ScreenMatch;

public class FiltroRecomendacao {
    private String recomendacao;

    public void Filtrar(Classificavel classificavel){
        if(classificavel.getClassificacao() >= 4.0){
            System.out.println("Favoritos da galera!");
        } else if(classificavel.getClassificacao() >= 2) {
            System.out.println("Bem avaliado");
        } else {
            System.out.println("Coloque na sua lista para assistir depois");
        }
    }
}
