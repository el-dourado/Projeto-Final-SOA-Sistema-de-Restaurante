package br.com.restaurante.servidor;

import br.com.restaurante.contratos.*;
import br.com.restaurante.dominio.PapelUsuario;
import jakarta.annotation.Resource;
import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceContext;

@WebService(
        serviceName = "CategoriaService",
        portName = "CategoriaServicePort",
        targetNamespace = "http://restaurante.com.br/soap/v1",
        endpointInterface = "br.com.restaurante.contratos.CategoriaServicePort"
)
public class CategoriaEndpoint implements CategoriaServicePort {
    @Resource
    private WebServiceContext wsContext;

    @Override
    public CriarCategoriaResponse criarCategoria(CriarCategoriaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            CriarCategoriaResponse res = new CriarCategoriaResponse();
            res.setCategoria(SoapDtos.categoria(ContextoAplicacao.aplicacao().criarCategoria(req.getNome(), req.isAtiva())));
            return res;
        });
    }

    @Override
    public ConsultarCategoriaResponse consultarCategoria(ConsultarCategoriaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ConsultarCategoriaResponse res = new ConsultarCategoriaResponse();
            res.setCategoria(SoapDtos.categoria(ContextoAplicacao.aplicacao().consultarCategoria(req.getId())));
            return res;
        });
    }

    @Override
    public ListarCategoriasResponse listarCategorias(ListarCategoriasRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ListarCategoriasResponse res = new ListarCategoriasResponse();
            ContextoAplicacao.aplicacao().listarCategorias().forEach(c -> res.getCategorias().add(SoapDtos.categoria(c)));
            return res;
        });
    }

    @Override
    public AtualizarCategoriaResponse atualizarCategoria(AtualizarCategoriaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            AtualizarCategoriaResponse res = new AtualizarCategoriaResponse();
            res.setCategoria(SoapDtos.categoria(ContextoAplicacao.aplicacao().atualizarCategoria(req.getId(), req.getNome(), req.isAtiva())));
            return res;
        });
    }

    @Override
    public ExcluirCategoriaResponse excluirCategoria(ExcluirCategoriaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            ContextoAplicacao.aplicacao().excluirCategoria(req.getId());
            ExcluirCategoriaResponse res = new ExcluirCategoriaResponse();
            res.setExcluida(true);
            return res;
        });
    }
}
