package org.example;

public class Harlequin extends Gecko {
    protected String corDaMalha;
    protected int intensidadeDaCor;

    // Construtor sem parâmetros
    public Harlequin() {
        this("Desconhecida", "Desconhecida", "Desconhecido", 0, 0.0, false, "Desconhecida", 0);
    }

    // Construtor com parâmetros
    public Harlequin(String especie, String cor, String sexo, int ano, double preco, boolean disponivel, String corDaMalha, int intensidadeDaCor) {
        super(especie, cor, sexo, ano, preco, disponivel);
        this.corDaMalha = corDaMalha;
        this.intensidadeDaCor = intensidadeDaCor;
    }

    // Construtor de cópia
    public Harlequin(Harlequin harlequin) {
        this(harlequin.especie, harlequin.cor, harlequin.sexo, harlequin.ano, harlequin.preco, harlequin.disponivel, harlequin.corDaMalha, harlequin.intensidadeDaCor);
    }

    // Métodos de acesso (getters e setters)
    public String getCorDaMalha() {
        return corDaMalha;
    }

    public void setCorDaMalha(String corDaMalha) {
        this.corDaMalha = corDaMalha;
    }

    public int getIntensidadeDaCor() {
        return intensidadeDaCor;
    }

    public void setIntensidadeDaCor(int intensidadeDaCor) {
        this.intensidadeDaCor = intensidadeDaCor;
    }

    // Sobrescrever o método print
    @Override
    public void print() {
        super.print();
        System.out.println("Harlequin{" +
                "corDaMalha='" + corDaMalha + '\'' +
                ", intensidadeDaCor=" + intensidadeDaCor +
                '}');
    }
}
