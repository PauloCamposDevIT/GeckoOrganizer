package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Gecko> geckos = new ArrayList<>();

        Gecko gecko1 = new Harlequin("Crested Gecko", "Laranja", "Fêmea", 2020, 150.00, true, "Laranja", 7);
        Gecko gecko2 = new Tiger("Leopard Gecko", "Amarelo", "Macho", 2019, 200.00, true, "Preto", true);
        Gecko gecko3 = new Pinstripe("Crested Gecko", "Laranja", "Fêmea", 2020, 180.00, true, "Laranja", 8, true, "Cauda");

        geckos.add(gecko1);
        geckos.add(gecko2);
        geckos.add(gecko3);

        for (Gecko gecko : geckos) {
            gecko.print();
        }

        gecko1.compraDeGecko();
        System.out.println(gecko1);

        Gecko.multiCompra(new Gecko[]{gecko2, gecko3});
        for (Gecko gecko : geckos) {
            System.out.println(gecko);
        }
    }
}
