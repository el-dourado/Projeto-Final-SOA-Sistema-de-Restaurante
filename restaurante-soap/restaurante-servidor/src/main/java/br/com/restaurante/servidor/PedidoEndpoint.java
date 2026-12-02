package br.com.restaurante.servidor;

import br.com.restaurante.contratos.*;
import br.com.restaurante.dominio.PapelUsuario;
import jakarta.annotation.Resource;
import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceContext;

@WebService(
        serviceName = "PedidoService",
        portName = "PedidoServicePort",
        targetNamespace = "http://restaurante.com.br/soap/v1",
        endpointInterface = "br.com.restaurante.contratos.PedidoServicePort"
)
public class PedidoEndpoint implements PedidoServicePort {
    @Resource
    private WebServiceContext wsContext;

    @Override
    public AbrirPedidoResponse abrirPedido(AbrirPedidoRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            AbrirPedidoResponse res = new AbrirPedidoResponse();
            res.setPedido(SoapDtos.pedido(ContextoAplicacao.aplicacao().abrirPedido(req.getMesaId())));
            return res;
        });
    }

    @Override
    public ConsultarPedidoResponse consultarPedido(ConsultarPedidoRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ConsultarPedidoResponse res = new ConsultarPedidoResponse();
            res.setPedido(SoapDtos.pedido(ContextoAplicacao.aplicacao().consultarPedido(req.getId())));
            return res;
        });
    }

    @Override
    public ListarPedidosResponse listarPedidos(ListarPedidosRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ListarPedidosResponse res = new ListarPedidosResponse();
            ContextoAplicacao.aplicacao().listarPedidos().forEach(p -> res.getPedidos().add(SoapDtos.pedido(p)));
            return res;
        });
    }

    @Override
    public ListarPedidosPorMesaResponse listarPedidosPorMesa(ListarPedidosPorMesaRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            ListarPedidosPorMesaResponse res = new ListarPedidosPorMesaResponse();
            ContextoAplicacao.aplicacao().listarPedidosPorMesa(req.getMesaId())
                    .forEach(p -> res.getPedidos().add(SoapDtos.pedido(p)));
            return res;
        });
    }

    @Override
    public AdicionarItemResponse adicionarItem(AdicionarItemRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            AdicionarItemResponse res = new AdicionarItemResponse();
            res.setPedido(SoapDtos.pedido(ContextoAplicacao.aplicacao().adicionarItem(
                    req.getPedidoId(), req.getProdutoId(), req.getQuantidade())));
            return res;
        });
    }

    @Override
    public AtualizarQuantidadeItemResponse atualizarQuantidadeItem(AtualizarQuantidadeItemRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            AtualizarQuantidadeItemResponse res = new AtualizarQuantidadeItemResponse();
            res.setPedido(SoapDtos.pedido(ContextoAplicacao.aplicacao().atualizarQuantidadeItem(
                    req.getPedidoId(), req.getItemId(), req.getNovaQuantidade())));
            return res;
        });
    }

    @Override
    public RemoverItemResponse removerItem(RemoverItemRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            RemoverItemResponse res = new RemoverItemResponse();
            res.setPedido(SoapDtos.pedido(ContextoAplicacao.aplicacao().removerItem(
                    req.getPedidoId(), req.getItemId())));
            return res;
        });
    }

    @Override
    public FecharPedidoResponse fecharPedido(FecharPedidoRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            FecharPedidoResponse res = new FecharPedidoResponse();
            res.setPedido(SoapDtos.pedido(ContextoAplicacao.aplicacao().fecharPedido(req.getPedidoId())));
            return res;
        });
    }

    @Override
    public CancelarPedidoResponse cancelarPedido(CancelarPedidoRequest req) throws RestauranteFault {
        return AutorizacaoSoap.executar(wsContext, new PapelUsuario[]{PapelUsuario.ADMIN, PapelUsuario.GARCOM}, () -> {
            CancelarPedidoResponse res = new CancelarPedidoResponse();
            res.setPedido(SoapDtos.pedido(ContextoAplicacao.aplicacao().cancelarPedido(req.getPedidoId())));
            return res;
        });
    }
}
