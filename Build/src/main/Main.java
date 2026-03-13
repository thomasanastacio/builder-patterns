package main;

import builder.PedidoBuilder;
import model.Pedido;

public class Main {
    public static void main(String[] args) {
        // Caso 1 - Hamburguer válido (delivery + pix)
        try {
            Pedido pedido1 = new PedidoBuilder()
                    .tipoHamburguer()
                    .tamanhoM()
                    .tipoPao("BRIOCHE")
                    .addItem("X-Bacon")
                    .pagarComPix()
                    .entregaDelivery("Rua das Flores, 123")
                    .comObservacao("sem cebola")
                    .build();

            System.out.println("CASO 1 - Hamburguer válido:");
            pedido1.printResumo();
        } catch (IllegalStateException e) {
            System.out.println("Erro no caso 1: " + e.getMessage());
        }

        // Caso 2 - Pizza válida (retirada + cartão + borda)
        try {
            Pedido pedido2 = new PedidoBuilder()
                    .tipoPizza()
                    .tamanhoG()
                    .tipoMassa("FINA")
                    .addItem("Pizza Calabresa")
                    .comBordaRecheada()
                    .pagarComCartao()
                    .entregaRetirada()
                    .comCupom("10OFF")
                    .build();

            System.out.println("CASO 2 - Pizza válida:");
            pedido2.printResumo();
        } catch (IllegalStateException e) {
            System.out.println("Erro no caso 2: " + e.getMessage());
        }

        // Caso 3 - Dinheiro com troco válido
        try {
            Pedido pedido3 = new PedidoBuilder()
                    .tipoHamburguer()
                    .tamanhoP()
                    .tipoPao("TRADICIONAL")
                    .addItem("X-Salada")
                    .pagarComDinheiro()
                    .comTrocoPara(100.0)
                    .entregaRetirada()
                    .build();

            System.out.println("CASO 3 - Dinheiro com troco:");
            pedido3.printResumo();
        } catch (IllegalStateException e) {
            System.out.println("Erro no caso 3: " + e.getMessage());
        }

        // Caso 4 - Pedido inválido (pizza sem massa)
        try {
            Pedido pedido4 = new PedidoBuilder()
                    .tipoPizza()
                    .tamanhoM()
                    .addItem("Pizza Margherita")
                    .pagarComCartao()
                    .entregaRetirada()
                    .build();

            System.out.println("CASO 4 - Pedido inválido (deveria falhar):");
            pedido4.printResumo();
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}