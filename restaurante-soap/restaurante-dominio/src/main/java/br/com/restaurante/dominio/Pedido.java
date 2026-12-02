package br.com.restaurante.dominio;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record Pedido(
        long id,
        long mesaId,
        StatusPedido status,
        LocalDateTime abertoEm,
        LocalDateTime fechadoEm,
        List<ItemPedido> itens) {

    public Pedido {
        if (mesaId <= 0) {
            throw new IllegalArgumentException("Mesa obrigatoria para o pedido.");
        }
        if (status == null) {
            status = StatusPedido.ABERTO;
        }
        if (abertoEm == null) {
            abertoEm = LocalDateTime.now();
        }
        itens = itens == null ? List.of() : List.copyOf(itens);
    }

    public BigDecimal total() {
        return itens.stream()
                .map(ItemPedido::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
