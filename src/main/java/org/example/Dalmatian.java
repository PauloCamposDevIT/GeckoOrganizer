package org.example;

public class Dalmatian extends Harlequin {
    private Boolean superDalmatian;

    public Dalmatian(String especie, String cor, String sexo, int ano, double preco, boolean disponivel,
                     String corDaMalha, int intensidadeDaCor, Boolean superDalmatian) {
        super(especie, cor, sexo, ano, preco, disponivel, corDaMalha, intensidadeDaCor);
        this.superDalmatian = superDalmatian;
    }

    @Override
    public String toString() {
        return "Dalmatian{" +
                "superDalmatian=" + superDalmatian +
                ", corDaMalha='" + corDaMalha + '\'' +
                ", intensidadeDaCor=" + intensidadeDaCor +
                ", especie='" + especie + '\'' +
                ", cor='" + cor + '\'' +
                ", sexo='" + sexo + '\'' +
                ", ano=" + ano +
                ", preco=" + preco +
                ", disponivel=" + disponivel +
                '}';
    }
}
