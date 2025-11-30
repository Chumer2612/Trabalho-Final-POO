package model;

public class Latte extends Bebida {
    public Latte() {
        super("Latte", 9.00);
    }

    @Override
    public String preparar() {
        return "Vaporizando leite e adicionando ao espresso - preparando um Latte!";
    }
}