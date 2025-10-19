package org.example;

public class Pinstripe extends Harlequin {
    private boolean full;
    private String localDaFalha;

    // Construtor sem parâmetros
    public Pinstripe() {
        this("Desconhecida", "Desconhecida", "Desconhecido", 0, 0.0, false, "Desconhecida", 0, false, "Desconhecido");
    }

    // Construtor com parâmetros
    public Pinstripe(String especie, String cor, String sexo, int ano, double preco, boolean disponivel, String corDaMalha, int intensidadeDaCor, boolean full, String localDaFalha) {
        super(especie, cor, sexo, ano, preco, disponivel, corDaMalha, intensidadeDaCor);
        this.full = full;
        this.localDaFalha = localDaFalha;
    }

    // Construtor de cópia
    public Pinstripe(Pinstripe pinstripe) {
        this(pinstripe.especie, pinstripe.cor, pinstripe.sexo, pinstripe.ano, pinstripe.preco, pinstripe.disponivel, pinstripe.corDaMalha, pinstripe.intensidadeDaCor, pinstripe.full, pinstripe.localDaFalha);
    }

    // Métodos de acesso (getters e setters)
    public boolean isFull() {
        return full;
    }

    public void setFull(boolean full) {
        this.full = full;
    }

    public String getLocalDaFalha() {
        return localDaFalha;
    }

    public void setLocalDaFalha(String localDaFalha) {
        this.localDaFalha = localDaFalha;
    }

    // Sobrescrever o método print
    @Override
    public void print() {
        super.print();
        System.out.println("Pinstripe{" +
                "full=" + full +
                ", localDaFalha='" + localDaFalha + '\'' +
                '}');
    }
}
