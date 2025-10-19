package org.example;

import java.util.Objects;

public class Gecko implements Printable, Cloneable {
    protected String especie;
    protected String cor;
    protected String sexo;
    protected int ano;
    protected double preco;
    protected boolean disponivel;
    protected static int totalGeckos;

    // Construtor sem parâmetros
    public Gecko() {
        this("Desconhecida", "Desconhecida", "Desconhecido", 0, 0.0, false);
    }

    // Construtor com parâmetros
    public Gecko(String especie, String cor, String sexo, int ano, double preco, boolean disponivel) {
        this.especie = especie;
        this.cor = cor;
        this.sexo = sexo;
        this.ano = ano;
        this.preco = preco;
        this.disponivel = disponivel;
        totalGeckos++;
    }

    // Construtor de cópia
    public Gecko(Gecko gecko) {
        this(gecko.especie, gecko.cor, gecko.sexo, gecko.ano, gecko.preco, gecko.disponivel);
    }

    // Métodos de acesso (getters e setters)
    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    // Métodos clone, equals e toString
    @Override
    public Gecko clone() {
        return new Gecko(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Gecko gecko = (Gecko) o;
        return ano == gecko.ano &&
                Double.compare(gecko.preco, preco) == 0 &&
                disponivel == gecko.disponivel &&
                Objects.equals(especie, gecko.especie) &&
                Objects.equals(cor, gecko.cor) &&
                Objects.equals(sexo, gecko.sexo);
    }

    @Override
    public String toString() {
        return "Gecko{" +
                "especie='" + especie + '\'' +
                ", cor='" + cor + '\'' +
                ", sexo='" + sexo + '\'' +
                ", ano=" + ano +
                ", preco=" + preco +
                ", disponivel=" + disponivel +
                '}';
    }

    // Método print
    @Override
    public void print() {
        System.out.println(this.toString());
    }

    // Método compraDeGecko
    public void compraDeGecko() {
        if (disponivel) {
            System.out.println("Gecko comprado com sucesso!");
            disponivel = false;
        } else {
            System.out.println("Gecko não disponível para compra.");
        }
    }

    // Método multiCompra
    public static void multiCompra(Gecko[] geckos) {
        for (Gecko gecko : geckos) {
            gecko.compraDeGecko();
        }
    }
}
