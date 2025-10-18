package Modulo3Parte2;

import ScreenMatch.Filme;
import ScreenMatch.CalculadoraDeTempo;

public class Main {
    public static void main(String[] args) {
        Filme divertidamente = new Filme();
        divertidamente.setDiretor("Nome do diretor");
        divertidamente.setDuracaoEmMinutos(180);
        divertidamente.setIncluidoNoPlano(true);
        divertidamente.setNome("Divertidamente");
        divertidamente.setAnoDeLancamento(2018);

        CalculadoraDeTempo calcTempo = new CalculadoraDeTempo();
        calcTempo.inclui(divertidamente);
        System.out.println((calcTempo.getTempoTotal()));
    }
}
