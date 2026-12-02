package br.com.restaurante.servidor;

import br.com.restaurante.aplicacao.AcessoNegado;
import br.com.restaurante.aplicacao.ErroAplicacao;
import br.com.restaurante.aplicacao.UsuarioAutenticado;
import br.com.restaurante.contratos.RestauranteFault;
import br.com.restaurante.contratos.RestauranteFaultType;
import br.com.restaurante.dominio.PapelUsuario;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.xml.ws.WebServiceContext;
import jakarta.xml.ws.handler.MessageContext;

import java.util.Arrays;
import java.util.function.Supplier;

public final class AutorizacaoSoap {
    private AutorizacaoSoap() {}

    public static <T> T executar(WebServiceContext wsContext, PapelUsuario[] papeisPermitidos, Supplier<T> acao)
            throws RestauranteFault {
        try {
            verificarPapel(wsContext, papeisPermitidos);
            return acao.get();
        } catch (ErroAplicacao e) {
            throw converterFalha(e.getCodigo(), e.getMessage());
        } catch (IllegalArgumentException e) {
            throw converterFalha("VALIDACAO", e.getMessage());
        } catch (Exception e) {
            throw converterFalha("ERRO_INTERNO", "Falha inesperada no servidor: " + e.getMessage());
        }
    }

    private static void verificarPapel(WebServiceContext wsContext, PapelUsuario[] permitidos) {
        MessageContext mc = wsContext.getMessageContext();
        HttpServletRequest req = (HttpServletRequest) mc.get(MessageContext.SERVLET_REQUEST);
        if (req == null) {
            throw new AcessoNegado("Contexto HTTP indisponivel.");
        }
        UsuarioAutenticado user = (UsuarioAutenticado) req.getAttribute("usuarioAutenticado");
        if (user == null) {
            throw new AcessoNegado("Usuario nao autenticado.");
        }
        boolean autorizado = Arrays.stream(permitidos).anyMatch(p -> p == user.papel());
        if (!autorizado) {
            throw new AcessoNegado("Operacao nao permitida para o papel " + user.papel() + ".");
        }
    }

    private static RestauranteFault converterFalha(String codigo, String mensagem) {
        RestauranteFaultType faultInfo = new RestauranteFaultType();
        faultInfo.setCodigo(codigo);
        faultInfo.setMensagem(mensagem == null ? "Erro na operacao" : mensagem);
        return new RestauranteFault(faultInfo.getMensagem(), faultInfo);
    }
}
