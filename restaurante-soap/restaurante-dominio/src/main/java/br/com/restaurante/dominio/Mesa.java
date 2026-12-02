package br.com.restaurante.dominio;

public record Mesa(long id, int numero, boolean ativa) {
    public Mesa {
        if (numero <= 0) {
            throw new IllegalArgumentException("O numero da mesa deve ser positivo.");
        }
    }
}
