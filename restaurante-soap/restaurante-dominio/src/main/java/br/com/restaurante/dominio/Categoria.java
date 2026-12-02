package br.com.restaurante.dominio;

public record Categoria(long id, String nome, boolean ativa) {
    public Categoria {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da categoria e obrigatorio.");
        }
        nome = nome.trim();
    }
}
