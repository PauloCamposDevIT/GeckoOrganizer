package org.example;

public class Patternless extends Gecko {
    private Boolean biColor;
    private String cor2;

    public Patternless(String especie, String cor, String sexo, int ano, double preco, boolean disponivel,
                       Boolean biColor, String cor2) {
        super(especie, cor, sexo, ano, preco, disponivel);
        this.biColor = biColor;
        this.cor2 = cor2;
    }

    @Override
    public String toString() {
        return "Patternless{" +
                "biColor=" + biColor +
                ", cor2='" + cor2 + '\'' +
                ", especie='" + especie + '\'' +
                ", cor='" + cor + '\'' +
                ", sexo='" + sexo + '\'' +
                ", ano=" + ano +
                ", preco=" + preco +
                ", disponivel=" + disponivel +
                '}';
    }
}
