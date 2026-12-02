package br.com.restaurante.aplicacao;

public class AcessoNegado extends ErroAplicacao {
    public AcessoNegado(String mensagem) {
        super("ACESSO_NEGADO", mensagem);
    }
}
