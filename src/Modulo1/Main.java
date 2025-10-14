package Modulo1;

import Modulo2.Aluno2;

public class Main {
    public static void main(String[] args) {
        Aluno2 aluno = new Aluno2();

        aluno.setNotas(0, 5);
        aluno.setNotas(1, 6);
        aluno.setNotas(2, 7);
        aluno.setNotas(3, 8);

        double alunoNota = aluno.calcularMedia();
        System.out.println(alunoNota);
    }
}