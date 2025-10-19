package Modulo4.Animal;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Animal {

    protected String nome;
    protected char genero;

    public void emitirSom(){

    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setGenero(char genero){
        char c = Character.toUpperCase(genero);

        if(c == 'M' || c == 'F'){
            this.genero = c;
        } else {
            throw new IllegalArgumentException("Genero invalido: '" + genero + "'. Deve ser M ou F.");
        }
    }
    public char getGenero(){
        return genero;
    }
}



