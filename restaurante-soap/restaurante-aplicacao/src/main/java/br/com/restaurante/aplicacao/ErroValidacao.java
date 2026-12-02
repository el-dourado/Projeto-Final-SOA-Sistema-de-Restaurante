package br.com.restaurante.aplicacao;

public class ErroValidacao extends ErroAplicacao {
    public ErroValidacao(String mensagem) {
        super("VALIDACAO", mensagem);
    }
}
