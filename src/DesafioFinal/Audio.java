package DesafioFinal;

public class Audio {
    int duracaoEmMinutos;
    int duracaoEmSegundos;
    String duracaoFormatada;
    double avaliacao;
    int totalDeReproducoes;
    int curtidas;
    public String autor;

    int totalDeAvaliacoes;
    double somaDasNotas;

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void setDuracaoEmSegundos(int duracaoEmSegundos) {
        this.duracaoEmSegundos = duracaoEmSegundos;
    }
    public void setDuracaoFormatada(){
        this.duracaoFormatada = this.duracaoEmMinutos+":"+this.duracaoEmSegundos;
    }

    public double getAvaliacao() {
        this.avaliacao = somaDasNotas/totalDeAvaliacoes;

        return this.avaliacao;
    }
    public void avaliar(double avaliacao){
        this.totalDeAvaliacoes++;
        somaDasNotas+= avaliacao;
    }

    public String getDuracaoFormatada() {
        return duracaoEmMinutos+":"+duracaoEmSegundos;
    }

    public void reproduzir(){
        totalDeReproducoes++;
    }
}
