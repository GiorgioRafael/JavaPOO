package Desafio4;

public class Main {
    public static void main(String[] args) {
        String dash = "===================================================";
        double valorQueTenhoEmDolares = 100;

        ConversorMoeda conversorMoeda = new ConversorMoeda();

        double valorConvertido = conversorMoeda.converterDolarParaReal(valorQueTenhoEmDolares);
        System.out.println(valorConvertido);
        System.out.println(dash);

        TabuadaMultiplicacao tabuada = new TabuadaMultiplicacao();
        tabuada.mostrarTabuada(10);

        System.out.println(dash);
        Produto produto = new Produto();
        produto.setPreco(1000);
        produto.setQuantidadeDeVendas(65);
        System.out.println(produto.calculaPrecoFinal());
    }
}