package Modulo2;

public class Aluno2 {

    private String nome;
    private double[] notas = new double[4];

    public String getNome() {
        return nome;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(int index, double nota) {
        notas[index] = nota;
    }

    public double calcularMedia(){
        double soma = 0;
        for(double nota : notas){
            soma += nota;
        }

        return (double) soma/notas.length;
    }
}
