package Modulo4.Animal;

public class Cachorro extends Animal{
    @Override
    public void emitirSom() {
        System.out.println("Au! au!");

    }
    public void abanarRabo(){
        System.out.println("o" + this.nome + " esta abanando o rabo!");
    }

}
