package br.com.restaurante.aplicacao;

public class ConflitoNegocio extends ErroAplicacao {
    public ConflitoNegocio(String mensagem) {
        super("CONFLITO", mensagem);
    }
}
