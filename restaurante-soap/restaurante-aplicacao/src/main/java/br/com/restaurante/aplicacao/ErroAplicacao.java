package br.com.restaurante.aplicacao;

public class ErroAplicacao extends RuntimeException {
    private final String codigo;

    public ErroAplicacao(String codigo, String mensagem) {
        super(mensagem);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
