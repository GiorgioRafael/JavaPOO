package Desafio4;

public class ConversorTemperaturaPadrao implements ConversorTemperatura {
    @Override
    public double celsiusParaFarenheit(double celsius) {
        //\(F=(C\times 1.8)+32\)
        return ( celsius*1.8 ) + 32;
    }

    @Override
    public double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32)/1.8;
    }
}
