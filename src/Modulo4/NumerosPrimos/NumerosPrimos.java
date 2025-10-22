package Modulo4.NumerosPrimos;

public class NumerosPrimos {

    public boolean verificarPrimalidade(int numero){
        //verifica divisores de dois ate a raiz quadrada do numero, se encontrar
        //algum divisor, nao e primo
        if (numero <= 1) return false;
        if (numero == 2 || numero == 3) return true;

        for (long i = 2; i * i <= numero; i++) {
            if (numero % i == 0) {
                return false; // Encontrou um divisor, logo não é primo.
            }
        }
        return true;
    }

    public void listarPrimos(){

    }
}
