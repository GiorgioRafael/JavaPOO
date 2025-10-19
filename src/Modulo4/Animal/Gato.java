package Modulo4.Animal;

public class Gato extends Animal{
    @Override
    public void emitirSom(){
        System.out.println("miau! miau!");
    }

    public void arranharMovel(String prefixo,String movel){
        System.out.println("O(a) "+ this.nome+ " esta arranhando "+prefixo +" "+ movel+"!");
    }
}





