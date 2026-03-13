package builder;

import java.util.ArrayList;
import java.util.List;
import model.Pedido;

public class PedidoBuilder {
    private String tipo;
    private String tamanho;
    private String pagamento;
    private List<String> itens = new ArrayList<>();
    private String tipoPao;
    private String tipoMassa;
    private boolean bordaRecheada = false;
    private String entrega;
    private String enderecoEntrega;
    private String cupom;
    private String observacao;
    private Double trocoPara;

    public PedidoBuilder tipoHamburguer() {
        this.tipo = "HAMBURGUER";
        return this;
    }

    public PedidoBuilder tipoPizza() {
        this.tipo = "PIZZA";
        return this;
    }

    public PedidoBuilder tamanhoP() {
        this.tamanho = "P";
        return this;
    }

    public PedidoBuilder tamanhoM() {
        this.tamanho = "M";
        return this;
    }

    public PedidoBuilder tamanhoG() {
        this.tamanho = "G";
        return this;
    }

    public PedidoBuilder pagarComPix() {
        this.pagamento = "PIX";
        return this;
    }

    public PedidoBuilder pagarComCartao() {
        this.pagamento = "CARTAO";
        return this;
    }

    public PedidoBuilder pagarComDinheiro() {
        this.pagamento = "DINHEIRO";
        return this;
    }

    public PedidoBuilder comTrocoPara(double valor) {
        this.trocoPara = valor;
        return this;
    }

    public PedidoBuilder entregaDelivery(String endereco) {
        this.entrega = "DELIVERY";
        this.enderecoEntrega = endereco;
        return this;
    }

    public PedidoBuilder entregaRetirada() {
        this.entrega = "RETIRADA";
        this.enderecoEntrega = null;
        return this;
    }

    public PedidoBuilder tipoPao(String pao) {
        this.tipoPao = pao;
        return this;
    }

    public PedidoBuilder tipoMassa(String massa) {
        this.tipoMassa = massa;
        return this;
    }

    public PedidoBuilder comBordaRecheada() {
        this.bordaRecheada = true;
        return this;
    }

    public PedidoBuilder semBordaRecheada() {
        this.bordaRecheada = false;
        return this;
    }

    public PedidoBuilder addItem(String item) {
        this.itens.add(item);
        return this;
    }

    public PedidoBuilder comCupom(String cupom) {
        this.cupom = cupom;
        return this;
    }

    public PedidoBuilder comObservacao(String obs) {
        this.observacao = obs;
        return this;
    }

    public Pedido build() {
        validarPedido();
        return new Pedido(tipo, tamanho, pagamento, itens, tipoPao, tipoMassa,
                bordaRecheada, entrega, enderecoEntrega, cupom,
                observacao, trocoPara);
    }

    private void validarPedido() {

        if (tipo == null || (!tipo.equals("HAMBURGUER") && !tipo.equals("PIZZA"))) {
            throw new IllegalStateException("Tipo deve ser HAMBURGUER ou PIZZA");
        }

        if (tamanho == null || (!tamanho.equals("P") && !tamanho.equals("M") && !tamanho.equals("G"))) {
            throw new IllegalStateException("Tamanho deve ser P, M ou G");
        }

        if (pagamento == null || (!pagamento.equals("PIX") && !pagamento.equals("CARTAO") && !pagamento.equals("DINHEIRO"))) {
            throw new IllegalStateException("Pagamento deve ser PIX, CARTAO ou DINHEIRO");
        }

        if (itens.isEmpty()) {
            throw new IllegalStateException("Pedido deve ter pelo menos 1 item");
        }


        if (tipo.equals("HAMBURGUER")) {
            if (tipoPao == null) {
                throw new IllegalStateException("Hambúrguer deve ter tipo de pão definido");
            }
            if (!tipoPao.equals("BRIOCHE") && !tipoPao.equals("TRADICIONAL") && !tipoPao.equals("INTEGRAL")) {
                throw new IllegalStateException("Tipo de pão deve ser BRIOCHE, TRADICIONAL ou INTEGRAL");
            }
            if (bordaRecheada) {
                throw new IllegalStateException("Hambúrguer não pode ter borda recheada");
            }
        }

        if (tipo.equals("PIZZA")) {
            if (tipoMassa == null) {
                throw new IllegalStateException("Pizza deve ter tipo de massa definido");
            }
            if (!tipoMassa.equals("FINA") && !tipoMassa.equals("TRADICIONAL") && !tipoMassa.equals("PAN")) {
                throw new IllegalStateException("Tipo de massa deve ser FINA, TRADICIONAL ou PAN");
            }
        }


        if (entrega == null) {
            throw new IllegalStateException("Tipo de entrega deve ser definido");
        }

        if (entrega.equals("DELIVERY")) {
            if (enderecoEntrega == null || enderecoEntrega.trim().isEmpty()) {
                throw new IllegalStateException("Delivery deve ter endereço de entrega");
            }
        } else if (!entrega.equals("RETIRADA")) {
            throw new IllegalStateException("Entrega deve ser RETIRADA ou DELIVERY");
        }


        if (!pagamento.equals("DINHEIRO") && trocoPara != null) {
            throw new IllegalStateException("Troco só pode ser informado para pagamento em dinheiro");
        }

        if (pagamento.equals("DINHEIRO") && trocoPara != null && trocoPara <= 0) {
            throw new IllegalStateException("Troco deve ser maior que zero");
        }
    }
}