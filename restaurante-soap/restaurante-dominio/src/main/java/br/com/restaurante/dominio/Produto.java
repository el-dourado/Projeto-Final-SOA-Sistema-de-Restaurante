package br.com.restaurante.dominio;

import java.math.BigDecimal;

public record Produto(
        long id,
        long categoriaId,
        String nome,
        String descricao,
        String imagemPath,
        BigDecimal preco,
        String porcao,
        boolean disponivel) {

    public Produto {
        if (categoriaId <= 0) {
            throw new IllegalArgumentException("A categoria do produto e obrigatoria.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto e obrigatorio.");
        }
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preco do produto deve ser maior que zero.");
        }
        nome = nome.trim();
        descricao = descricao == null ? "" : descricao.trim();
        imagemPath = imagemPath == null ? "" : imagemPath.trim();
        porcao = porcao == null ? "" : porcao.trim();
    }
}
