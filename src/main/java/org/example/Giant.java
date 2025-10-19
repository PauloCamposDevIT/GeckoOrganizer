package org.example;

public class Giant extends Tiger {
    private Boolean superGiant;
    private Boolean raptor;

    public Giant(String especie, String cor, String sexo, int ano, double preco, boolean disponivel,
                 String corDasRiscas, boolean corpoCompleto, Boolean superGiant, Boolean raptor) {
        super(especie, cor, sexo, ano, preco, disponivel, corDasRiscas, corpoCompleto);
        this.superGiant = superGiant;
        this.raptor = raptor;
    }

    @Override
    public String toString() {
        return "Giant{" +
                "superGiant=" + superGiant +
                ", raptor=" + raptor +
                ", corDasRiscas='" + corDasRiscas + '\'' +
                ", corpoCompleto=" + corpoCompleto +
                ", especie='" + especie + '\'' +
                ", cor='" + cor + '\'' +
                ", sexo='" + sexo + '\'' +
                ", ano=" + ano +
                ", preco=" + preco +
                ", disponivel=" + disponivel +
                '}';
    }
}
