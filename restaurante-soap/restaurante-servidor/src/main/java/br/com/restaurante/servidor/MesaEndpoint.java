package br.com.restaurante.servidor;

import br.com.restaurante.contratos.*;
import br.com.restaurante.dominio.PapelUsuario;
import jakarta.annotation.Resource;
import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceContext;

@WebService(
        serviceName = "MesaService",
        portName = "MesaServicePort",
        targetNamespace = "http://restaurante.com.br/soap/v1",
        endpointInterface = "br.com.restaurante.contratos.MesaServicePort"
)
public class MesaEndpoint implements MesaServicePort {
    @Resource
    private WebServiceContext wsContext;

    @Override
    public CriarMesaResponse criarMesa(CriarMesaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            CriarMesaResponse res = new CriarMesaResponse();
            res.setMesa(SoapDtos.mesa(ContextoAplicacao.aplicacao().criarMesa(req.getNumero(), req.isAtiva())));
            return res;
        });
    }

    @Override
    public ConsultarMesaResponse consultarMesa(ConsultarMesaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ConsultarMesaResponse res = new ConsultarMesaResponse();
            res.setMesa(SoapDtos.mesa(ContextoAplicacao.aplicacao().consultarMesa(req.getId())));
            return res;
        });
    }

    @Override
    public ListarMesasResponse listarMesas(ListarMesasRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ListarMesasResponse res = new ListarMesasResponse();
            ContextoAplicacao.aplicacao().listarMesas().forEach(m -> res.getMesas().add(SoapDtos.mesa(m)));
            return res;
        });
    }

    @Override
    public AtualizarMesaResponse atualizarMesa(AtualizarMesaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            AtualizarMesaResponse res = new AtualizarMesaResponse();
            res.setMesa(SoapDtos.mesa(ContextoAplicacao.aplicacao().atualizarMesa(req.getId(), req.getNumero(), req.isAtiva())));
            return res;
        });
    }

    @Override
    public ExcluirMesaResponse excluirMesa(ExcluirMesaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN}, () -> {
            ContextoAplicacao.aplicacao().excluirMesa(req.getId());
            ExcluirMesaResponse res = new ExcluirMesaResponse();
            res.setExcluida(true);
            return res;
        });
    }
}
