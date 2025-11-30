package model;

public abstract class Bebida {
    private String nome;
    private double preco;

    public Bebida(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public abstract String preparar();

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}