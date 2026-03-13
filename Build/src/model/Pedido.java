package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {
    private final String tipo;
    private final String tamanho;
    private final String pagamento;
    private final List<String> itens;
    private final String tipoPao;
    private final String tipoMassa;
    private final boolean bordaRecheada;
    private final String entrega;
    private final String enderecoEntrega;
    private final String cupom;
    private final String observacao;
    private final Double trocoPara;

    public Pedido(String tipo, String tamanho, String pagamento, List<String> itens,
                  String tipoPao, String tipoMassa, boolean bordaRecheada,
                  String entrega, String enderecoEntrega, String cupom,
                  String observacao, Double trocoPara) {
        this.tipo = tipo;
        this.tamanho = tamanho;
        this.pagamento = pagamento;
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        this.tipoPao = tipoPao;
        this.tipoMassa = tipoMassa;
        this.bordaRecheada = bordaRecheada;
        this.entrega = entrega;
        this.enderecoEntrega = enderecoEntrega;
        this.cupom = cupom;
        this.observacao = observacao;
        this.trocoPara = trocoPara;
    }

    public void printResumo() {
        System.out.println("\n=== RESUMO DO PEDIDO ===");
        System.out.println("Tipo: " + tipo);
        System.out.println("Tamanho: " + tamanho);
        System.out.println("Itens: " + String.join(", ", itens));

        if (tipo.equals("HAMBURGUER")) {
            System.out.println("Pão: " + tipoPao);
        } else if (tipo.equals("PIZZA")) {
            System.out.println("Massa: " + tipoMassa);
            System.out.println("Borda recheada: " + (bordaRecheada ? "Sim" : "Não"));
        }

        System.out.println("Forma de pagamento: " + pagamento);
        if (trocoPara != null) {
            System.out.println("Troco para: R$ " + String.format("%.2f", trocoPara));
        }

        System.out.println("Entrega: " + entrega);
        if (enderecoEntrega != null && !enderecoEntrega.isEmpty()) {
            System.out.println("Endereço: " + enderecoEntrega);
        }

        if (cupom != null && !cupom.isEmpty()) {
            System.out.println("Cupom: " + cupom);
        }

        if (observacao != null && !observacao.isEmpty()) {
            System.out.println("Observação: " + observacao);
        }
        System.out.println("========================\n");
    }


    public String getTipo() { return tipo; }
    public String getTamanho() { return tamanho; }
    public String getPagamento() { return pagamento; }
    public List<String> getItens() { return itens; }
    public String getTipoPao() { return tipoPao; }
    public String getTipoMassa() { return tipoMassa; }
    public boolean isBordaRecheada() { return bordaRecheada; }
    public String getEntrega() { return entrega; }
    public String getEnderecoEntrega() { return enderecoEntrega; }
    public String getCupom() { return cupom; }
    public String getObservacao() { return observacao; }
    public Double getTrocoPara() { return trocoPara; }
}