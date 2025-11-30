package model;

import java.util.ArrayList;
import java.util.List;

public class Caixa {
    private List<Pedido> vendas;

    public Caixa() {
        this.vendas = new ArrayList<>();
    }

    public void registrarPedido(Pedido pedido) {
        vendas.add(pedido);
    }

    public double getTotalArrecadado() {
        double total = 0;
        for (Pedido p : vendas) {
            total += p.getValorTotal();
        }
        return total;
    }

    public List<Pedido> getVendas() {
        return vendas;
    }
}