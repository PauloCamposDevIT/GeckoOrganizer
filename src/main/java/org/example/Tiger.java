package org.example;

public class Tiger extends Gecko {
    protected String corDasRiscas;
    protected boolean corpoCompleto;

    // Construtor sem parâmetros
    public Tiger() {
        this("Desconhecida", "Desconhecida", "Desconhecido", 0, 0.0, false, "Desconhecida", false);
    }

    // Construtor com parâmetros
    public Tiger(String especie, String cor, String sexo, int ano, double preco, boolean disponivel, String corDasRiscas, boolean corpoCompleto) {
        super(especie, cor, sexo, ano, preco, disponivel);
        this.corDasRiscas = corDasRiscas;
        this.corpoCompleto = corpoCompleto;
    }

    // Construtor de cópia
    public Tiger(Tiger tiger) {
        this(tiger.especie, tiger.cor, tiger.sexo, tiger.ano, tiger.preco, tiger.disponivel, tiger.corDasRiscas, tiger.corpoCompleto);
    }

    // Métodos de acesso (getters e setters)
    public String getCorDasRiscas() {
        return corDasRiscas;
    }

    public void setCorDasRiscas(String corDasRiscas) {
        this.corDasRiscas = corDasRiscas;
    }

    public boolean isCorpoCompleto() {
        return corpoCompleto;
    }

    public void setCorpoCompleto(boolean corpoCompleto) {
        this.corpoCompleto = corpoCompleto;
    }

    // Sobrescrever o método print
    @Override
    public void print() {
        super.print();
        System.out.println("Tiger{" +
                "corDasRiscas='" + corDasRiscas + '\'' +
                ", corpoCompleto=" + corpoCompleto +
                '}');
    }
}
