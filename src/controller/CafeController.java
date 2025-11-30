package controller;

import model.*;
import view.CafeView;
import java.util.Scanner;

public class CafeController {
    private Caixa caixa;
    private CafeView view;
    private Scanner scanner;

    public CafeController() {
        this.caixa = new Caixa();
        this.view = new CafeView();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean executando = true;
        while (executando) {
            view.mostrarMenuPrincipal();
            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    novoAtendimento();
                    break;
                case "2":
                    view.imprimirRelatorio(caixa);
                    break;
                case "3":
                    System.out.println("Fechando o sistema...");
                    executando = false;
                    break;
                default:
                    view.mostrarErro("Opção inválida!");
            }
        }
    }

    private void novoAtendimento() {
        System.out.print("Nome do Cliente: ");
        String nomeCliente = scanner.nextLine();
        Cliente cliente = new Cliente(nomeCliente);

        Pedido pedido = new Pedido(cliente);
        boolean pedindo = true;

        while (pedindo) {
            view.mostrarCardapio();
            String escolha = scanner.nextLine();

            if (escolha.equals("0")) {
                pedindo = false; // Cliente encerrou o pedido
            } else {
                Bebida bebida = criarBebida(escolha); // Método auxiliar
                if (bebida != null) {
                    pedido.adicionarItem(bebida);
                    view.mostrarPreparo(bebida);
                }
            }
        }

        if (!pedido.getItens().isEmpty()) {
            caixa.registrarPedido(pedido);
            System.out.println("Pedido de " + cliente.getNome() + " finalizado! Total: R$ " + pedido.getValorTotal());
        }
    }

    private Bebida criarBebida(String codigo) {
        switch (codigo) {
            case "1": return new Expresso();
            case "2": return new Latte();
            case "3": return new Mocha();
            default:
                view.mostrarErro("Opção inválida!");
                return null;
        }
    }
}