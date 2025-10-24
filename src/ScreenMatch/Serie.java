package ScreenMatch;

public class Serie extends Titulo{
    private int numTemporadas;
    private int[] episodiosPorTemporadas;
    private String[][] diretorDeCadaEpisodio;
    private int[][] minutosPorEpisodioPorTemporada;

    public void setTotalTemporadas(int totalTemporadas){
        this.numTemporadas = totalTemporadas;

        this.episodiosPorTemporadas = new int[totalTemporadas];

        this.diretorDeCadaEpisodio = new String[totalTemporadas][]; //segunda dimensao ainda esta null
        this.minutosPorEpisodioPorTemporada= new int[totalTemporadas][];
    }

    public void setContagemEpisodios(int temporada, int quantidadeEpisodios){
        int indice = temporada-1;
        if(this.numTemporadas == 0){
            System.out.println("Erro: Primeiro sete quantas temporadas a serie tem.");
            return;
        }
        if(indice < 0 || indice >= this.numTemporadas){
            System.out.println("Temporada Inválida.");
            return;
        }

        this.episodiosPorTemporadas[indice] = quantidadeEpisodios;

        this.diretorDeCadaEpisodio[indice] = new String[quantidadeEpisodios];
        this.minutosPorEpisodioPorTemporada[indice] = new int[quantidadeEpisodios];
    }

    public void exibeFichaTecnica() {
        super.exibeFichaTecnica();
        System.out.println("Número de temporadas: "+numTemporadas);
    }

    public void setMinutosPorEp(int temporada,int episodio, int minutosDoEp) {
        int indiceTemporada = temporada-1;
        int indiceEpisodio = episodio-1;

        // Verifica se a temporada é válida
        if (indiceTemporada < 0 || indiceTemporada >= this.numTemporadas) {
            System.out.println("Erro: Temporada " + temporada + " inválida.");
            return;
        }

        // Verifica se a contagem de episódios foi definida (evita NullPointerException)
        if (this.minutosPorEpisodioPorTemporada[indiceTemporada] == null) {
            System.out.println("Erro: Contagem de episódios não definida para temporada " + temporada);
            return;
        }

        // Verifica se o episódio é válido para aquela temporada
        if (indiceEpisodio < 0 || indiceEpisodio >= this.minutosPorEpisodioPorTemporada[indiceTemporada].length) {
            System.out.println("Erro: Episódio " + episodio + " inválido para a temporada " + temporada);
            return;
        }


        this.minutosPorEpisodioPorTemporada[indiceTemporada][indiceEpisodio] = minutosDoEp;
    }

    public void getDuracaoTemporada(int temporada){
        int duracaoMinutos = 0;
        int indiceTemporada = temporada-1;
        for(int i = 0; i < minutosPorEpisodioPorTemporada[indiceTemporada].length; i++){
            duracaoMinutos += minutosPorEpisodioPorTemporada[indiceTemporada][i];
        }
        System.out.println("Duração da temporada em minutos: " + duracaoMinutos);
    }
    

}
