package Desafio4;


//Crie uma classe ConversorMoeda que implementa uma interface ConversaoFinanceira com o método
// converterDolarParaReal() para converter um valor em dólar para reais.
// A classe deve receber o valor em dólar como parâmetro.
public class ConversorMoeda implements ConversaoFinanceira{

    public double precoUmDolarEmReais = 5.38;
    @Override
    public double converterDolarParaReal(double valorEmDolar) {
        return valorEmDolar* precoUmDolarEmReais;
    }
}
