package DesafioFinal;

public class Podcasts extends Audio{
    public String titulo;
    public String hosts;
    public String[] participantes;
    public String descricao;

    public String getHosts() {
        return hosts;
    }

    public void setHosts(String hosts) {
        this.hosts = hosts;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getParticipantesFormatado() {
        String participantesEmString = "";
        for(int i = 0; i < participantes.length; i++){
            participantesEmString += participantes[i];
            if(i < participantes.length -1){
                participantesEmString += ", ";
            }
        }
        return participantesEmString;
    }

    public void setParticipantes(String[] participantes) {
        this.participantes = participantes;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void exibeFichaTecnica(){
        System.out.println("Titulo: "+ titulo);
        System.out.println("Host: "+ hosts);
        System.out.println("Participantes: "+ getParticipantesFormatado());
        System.out.println("Duracao: "+ getDuracaoFormatada());
        System.out.println("Avaliacao: "+ getAvaliacao());
        System.out.println("Reproduzido: "+totalDeReproducoes+" vezes");
    }
}
