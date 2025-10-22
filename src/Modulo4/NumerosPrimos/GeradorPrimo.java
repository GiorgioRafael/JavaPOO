
package Modulo4.NumerosPrimos;

public class GeradorPrimo extends NumerosPrimos{

    public int GerarProximoPrimo(int numeroAtual){
        int proximoNumeroPrimo = 0;
        int proximoNumero = numeroAtual;
        while(proximoNumeroPrimo==0){
            proximoNumero +=1;
            if(verificarPrimalidade(proximoNumero)){
                proximoNumeroPrimo = proximoNumero;
            }

        }

        if(verificarPrimalidade(numeroAtual)){
            System.out.println("Numero atual é primo!");
            System.out.println("Proximo numero primo: "+proximoNumeroPrimo);
            return proximoNumeroPrimo;
        }
        else {
            System.out.println("Numero atual não é primo!");
            System.out.println("Proximo numero primo: "+proximoNumeroPrimo);
            return proximoNumeroPrimo;
        }
    }
}
