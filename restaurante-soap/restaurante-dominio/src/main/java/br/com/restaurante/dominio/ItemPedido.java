package br.com.restaurante.dominio;

import java.math.BigDecimal;

public record ItemPedido(
        long id,
        long pedidoId,
        long produtoId,
        String nomeProduto,
        BigDecimal precoUnitario,
        int quantidade) {

    public ItemPedido {
        if (produtoId <= 0) {
            throw new IllegalArgumentException("Produto invalido no item do pedido.");
        }
        if (nomeProduto == null || nomeProduto.isBlank()) {
            throw new IllegalArgumentException("Nome do produto obrigatorio no item.");
        }
        if (precoUnitario == null || precoUnitario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preco unitario invalido.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
    }

    public BigDecimal subtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
