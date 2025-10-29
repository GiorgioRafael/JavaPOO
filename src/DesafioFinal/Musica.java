package DesafioFinal;

public class Musica extends Audio{
    String album;
    String artista;
    String nomeMusica;


    public void setNomeMusica(String nomeMusica) {
        this.nomeMusica = nomeMusica;
    }

    public String getNomeMusica() {
        return nomeMusica;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }
    public void exibeFichaTecnica(){
        System.out.println("Nome da musica: "+ getNomeMusica());
        System.out.println("Artista: "+ getArtista());
        System.out.println("Album: "+ getAlbum());
        System.out.println("Duracao: "+ getDuracaoFormatada());
        System.out.println("Avaliacao: "+ getAvaliacao());
        System.out.println("Reproduzido: "+ totalDeReproducoes +" vezes");
    }

    String genero;
}
