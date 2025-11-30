package view;

import model.Bebida;
import model.Caixa;
import model.Pedido;

import java.util.Map;

public class CafeView {

    public void mostrarMenuPrincipal() {
        System.out.println("\n=== ☕ CAFÉ DO DESTINO ☕ ===");
        System.out.println("1. Fazer Pedido");
        System.out.println("2. Ver Relatório do Caixa");
        System.out.println("3. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public void mostrarCardapio() {
        System.out.println("\n--- Cardápio ---");
        System.out.println("1. Expresso (R$ 6.00)");
        System.out.println("2. Latte    (R$ 9.00)");
        System.out.println("3. Mocha    (R$ 11.00)");
        System.out.println("0. Finalizar Pedido");
        System.out.print("Qual a bebida de hoje? ");
    }

    public void mostrarPreparo(Bebida bebida) {
        System.out.println("\n>>> " + bebida.preparar());
        System.out.println("Pedido entregue: " + bebida.getNome());
        System.out.println("Mensagem do dia: Pedido confirmado para Joana!");
    }

    public void mostrarErro(String mensagem) {
        System.out.println("Erro: " + mensagem);
    }

    public void imprimirRelatorio(Caixa caixa) {
        System.out.println("\n=== 📄 RELATÓRIO DO CAIXA ===");
        System.out.println("Total de Pedidos Realizados: " + caixa.getVendas().size());
        System.out.printf("Total Arrecadado: R$ %.2f\n", caixa.getTotalArrecadado());
        System.out.println("------------------------------");

        for (Pedido p : caixa.getVendas()) {
            System.out.println("Cliente: " + p.getCliente().getNome());
            System.out.println("Itens:");
            for (Bebida b : p.getItens()) {
                System.out.println(" - " + b.getNome() + " (R$ " + b.getPreco() + ")");
            }
            System.out.printf("Total do Pedido: R$ %.2f\n", p.getValorTotal());
            System.out.println("------------------------------");
        }
    }
}