package Modulo1;

public class Musica {

    String titulo;
    String artista;
    int anoLancamento;
    double avaliacaoSum;
    int numAvaliacoes;

    void exibirFichaTecnica(){
        System.out.println("Titulo: " +titulo);
        System.out.println("Ano lançamento: " + anoLancamento);
        System.out.println("Avaliacao: " + calcularMediaAvalicoes());
        System.out.println("Titulo: " +titulo);
    }
    void avaliarMusica(double avaliacaoValor){
        numAvaliacoes++;
        avaliacaoSum += avaliacaoValor;
    }
    double calcularMediaAvalicoes(){
        double mediaFinal = avaliacaoSum / numAvaliacoes;
        return mediaFinal;
    }
}
