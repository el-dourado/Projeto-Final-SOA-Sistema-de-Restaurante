package br.com.restaurante.aplicacao;

public class RecursoNaoEncontrado extends ErroAplicacao {
    public RecursoNaoEncontrado(String mensagem) {
        super("NAO_ENCONTRADO", mensagem);
    }
}
