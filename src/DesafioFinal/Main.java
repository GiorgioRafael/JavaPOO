package DesafioFinal;

import static DesafioFinal.Main.getRandomAvaliacao;

public class Main {
    public static void main(String[] args) {
        String dash = "=================================================";
        Musica coldplayMusica = new Musica();

        for (int i = 0; i < 15; i++){
            coldplayMusica.avaliar( getRandomAvaliacao() );
        }
        for (int i = 0; i < 15; i++){
            coldplayMusica.reproduzir();
        }

        coldplayMusica.setArtista("Coldplay");
        coldplayMusica.setAlbum("Parachutes");
        coldplayMusica.setNomeMusica("Yellow");
        coldplayMusica.setDuracaoEmMinutos(4);
        coldplayMusica.setDuracaoEmSegundos(26);
        coldplayMusica.exibeFichaTecnica();
        System.out.println(dash);

        Podcasts podcast = new Podcasts();
        podcast.setTitulo("Tirando onda com o wesker");
        podcast.setDescricao("Flow games do davy jones com o convidado especial: wesker");
        podcast.setHosts("Davy Jones, Phoenix");
        String[] participantes = {"Wesker", "Igor3K"};
        podcast.setParticipantes(participantes);
        podcast.setDuracaoEmMinutos(55);
        podcast.setDuracaoEmSegundos(24);
        for (int i = 0; i < 100; i++){
            podcast.avaliar(getRandomAvaliacao());
        }
        for (int i = 0; i < 30; i++){
            podcast.reproduzir();
        }
        podcast.exibeFichaTecnica();
    }



    static double getRandomAvaliacao(){
        double avaliacao = Math.random() * 10;
        double valorTrimado = Math.round(avaliacao * 100.0) / 100.0;
        return valorTrimado;
    }
}
