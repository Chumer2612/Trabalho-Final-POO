package model;

public class Mocha extends Bebida {
    public Mocha() {
        super("Mocha", 11.00);
    }

    @Override
    public String preparar() {
        return "Misturando café, leite vaporizado e chocolate - preparando um Mocha!";
    }
}