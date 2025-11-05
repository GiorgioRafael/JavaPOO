package ScreenMatch;

public class Filme extends Titulo implements Classificavel{

    private String diretor;

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    @Override
    public double getClassificacao() {
        return getAvaliacao()/2;
    }

    public void avaliaFilme(double nota){
        if(nota >10) {
            System.out.println("Avaliacao maxima é 10.");
            System.out.println("Tenta avaliar de novo.");
        } else{
            avaliar(nota);
            System.out.println("Filme avaliado com sucesso.");
        }
    }

    @Override
    public String toString() {
        return "Filme: "+ this.getNome() + " (" + this.getAnoDeLancamento() + ")";
    }
}
