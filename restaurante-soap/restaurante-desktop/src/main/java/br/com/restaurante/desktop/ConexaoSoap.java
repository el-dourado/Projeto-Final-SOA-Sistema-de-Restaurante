package br.com.restaurante.desktop;

import br.com.restaurante.contratos.*;
import jakarta.xml.ws.BindingProvider;

import java.net.URL;

public class ConexaoSoap {
    private final String baseUrl;
    private final String usuario;
    private final String senha;

    public ConexaoSoap(String baseUrl, String usuario, String senha) {
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
        this.usuario = usuario;
        this.senha = senha;
    }

    public MesaServicePort mesas() throws Exception {
        MesaService service = new MesaService(new URL(baseUrl + "/soap/mesas?wsdl"));
        MesaServicePort port = service.getMesaServicePort();
        configurarAuth((BindingProvider) port, baseUrl + "/soap/mesas");
        return port;
    }

    public CategoriaServicePort categorias() throws Exception {
        CategoriaService service = new CategoriaService(new URL(baseUrl + "/soap/categorias?wsdl"));
        CategoriaServicePort port = service.getCategoriaServicePort();
        configurarAuth((BindingProvider) port, baseUrl + "/soap/categorias");
        return port;
    }

    public ProdutoServicePort produtos() throws Exception {
        ProdutoService service = new ProdutoService(new URL(baseUrl + "/soap/produtos?wsdl"));
        ProdutoServicePort port = service.getProdutoServicePort();
        configurarAuth((BindingProvider) port, baseUrl + "/soap/produtos");
        return port;
    }

    public PedidoServicePort pedidos() throws Exception {
        PedidoService service = new PedidoService(new URL(baseUrl + "/soap/pedidos?wsdl"));
        PedidoServicePort port = service.getPedidoServicePort();
        configurarAuth((BindingProvider) port, baseUrl + "/soap/pedidos");
        return port;
    }

    private void configurarAuth(BindingProvider bp, String endpoint) {
        bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endpoint);
        bp.getRequestContext().put(BindingProvider.USERNAME_PROPERTY, usuario);
        bp.getRequestContext().put(BindingProvider.PASSWORD_PROPERTY, senha);
    }
}
