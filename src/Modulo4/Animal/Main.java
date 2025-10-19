package Modulo4.Animal;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Gato aurora = new Gato();
        aurora.setNome("aurora");
        aurora.arranharMovel("o", "sofa");


        Scanner scanner = new Scanner(System.in);
        char[] generoAuroraToChar;
        while(true){
            System.out.println("Digite o genero do animal (M ou F)");
            String generoAurora = scanner.nextLine().toUpperCase();
            generoAuroraToChar = generoAurora.toCharArray();
            if(generoAuroraToChar.length == 0){
                System.out.println("Formato invalido.");
            } else{
                if(generoAuroraToChar[0] == 'M' || generoAuroraToChar[0] == 'F'){
                    aurora.setGenero(generoAuroraToChar[0]);
                    System.out.println("Genero: '" + aurora.getGenero()+ "' atribuido ao animal com sucesso.");
                    break;
                } else {
                    System.out.println("Formato invalido.");
                }
            }


        }
        char auroraGenero = aurora.getGenero();
        System.out.println("Genero do animal: " + auroraGenero);
    }
}
