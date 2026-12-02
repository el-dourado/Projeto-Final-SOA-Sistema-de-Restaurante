package br.com.restaurante.servidor;

import br.com.restaurante.aplicacao.AplicacaoRestaurante;
import br.com.restaurante.aplicacao.PortaCredenciais;
import br.com.restaurante.infraestrutura.Banco;
import br.com.restaurante.infraestrutura.CredenciaisExternas;
import br.com.restaurante.infraestrutura.RepositorioJdbc;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class ContextoAplicacao implements ServletContextListener {
    private static volatile AplicacaoRestaurante aplicacao;
    private static volatile PortaCredenciais credenciais;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        Banco banco = Banco.configurarDoAmbiente();
        banco.migrar();
        RepositorioJdbc repositorio = new RepositorioJdbc(banco);
        aplicacao = new AplicacaoRestaurante(repositorio);
        credenciais = CredenciaisExternas.carregarDoAmbiente();
    }

    public static AplicacaoRestaurante aplicacao() {
        if (aplicacao == null) {
            throw new IllegalStateException("AplicacaoRestaurante ainda nao foi inicializada.");
        }
        return aplicacao;
    }

    public static PortaCredenciais credenciais() {
        if (credenciais == null) {
            credenciais = CredenciaisExternas.carregarDoAmbiente();
        }
        return credenciais;
    }
}
