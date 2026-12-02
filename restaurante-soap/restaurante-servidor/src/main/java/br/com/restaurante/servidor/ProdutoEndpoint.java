package br.com.restaurante.servidor;

import br.com.restaurante.contratos.*;
import br.com.restaurante.dominio.PapelUsuario;
import jakarta.annotation.Resource;
import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceContext;

import java.math.BigDecimal;

@WebService(
        serviceName = "ProdutoService",
        portName = "ProdutoServicePort",
        targetNamespace = "http://restaurante.com.br/soap/v1",
        endpointInterface = "br.com.restaurante.contratos.ProdutoServicePort"
)
public class ProdutoEndpoint implements ProdutoServicePort {
    @Resource
    private WebServiceContext wsContext;

    @Override
    public CriarProdutoResponse criarProduto(CriarProdutoRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            CriarProdutoResponse res = new CriarProdutoResponse();
            res.setProduto(SoapDtos.produto(ContextoAplicacao.aplicacao().criarProduto(
                    req.getCategoriaId(),
                    req.getNome(),
                    req.getDescricao(),
                    req.getImagemPath(),
                    new BigDecimal(req.getPreco().replace(',', '.')),
                    req.getPorcao(),
                    req.isDisponivel()
            )));
            return res;
        });
    }

    @Override
    public ConsultarProdutoResponse consultarProduto(ConsultarProdutoRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ConsultarProdutoResponse res = new ConsultarProdutoResponse();
            res.setProduto(SoapDtos.produto(ContextoAplicacao.aplicacao().consultarProduto(req.getId())));
            return res;
        });
    }

    @Override
    public ListarProdutosResponse listarProdutos(ListarProdutosRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ListarProdutosResponse res = new ListarProdutosResponse();
            ContextoAplicacao.aplicacao().listarProdutos().forEach(p -> res.getProdutos().add(SoapDtos.produto(p)));
            return res;
        });
    }

    @Override
    public AtualizarProdutoResponse atualizarProduto(AtualizarProdutoRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            AtualizarProdutoResponse res = new AtualizarProdutoResponse();
            res.setProduto(SoapDtos.produto(ContextoAplicacao.aplicacao().atualizarProduto(
                    req.getId(),
                    req.getCategoriaId(),
                    req.getNome(),
                    req.getDescricao(),
                    req.getImagemPath(),
                    new BigDecimal(req.getPreco().replace(',', '.')),
                    req.getPorcao(),
                    req.isDisponivel()
            )));
            return res;
        });
    }

    @Override
    public ExcluirProdutoResponse excluirProduto(ExcluirProdutoRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            ContextoAplicacao.aplicacao().excluirProduto(req.getId());
            ExcluirProdutoResponse res = new ExcluirProdutoResponse();
            res.setExcluido(true);
            return res;
        });
    }
}
