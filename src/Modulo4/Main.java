package Modulo4;

import java.math.BigDecimal;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ModeloCarro virtus = new ModeloCarro();

        virtus.setNome("Virtus");
        virtus.setPrecos(140000.00, 150000.00, 135000.00);

        virtus.setModelo("Virtus 2025");
        System.out.println(Arrays.toString(virtus.getPrecos()));

        BigDecimal precoMedioVirtus = virtus.getPrecoMedio();
        System.out.println(precoMedioVirtus);
    }
}
