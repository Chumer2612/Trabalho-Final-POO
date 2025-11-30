package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Cliente cliente;
    private List<Bebida> itens;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Bebida bebida) {
        itens.add(bebida);
    }

    public double getValorTotal() {
        double total = 0;
        for (Bebida b : itens) {
            total += b.getPreco();
        }
        return total;
    }

    public List<Bebida> getItens() {
        return itens;
    }

    public Cliente getCliente() {
        return cliente;
    }
}