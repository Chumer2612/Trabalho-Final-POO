package model;

public class Expresso extends Bebida {
    public Expresso() {
        super("Expresso", 6.00);
    }

    @Override
    public String preparar() {
        return "Extraindo um espresso forte e aromático!";
    }
}