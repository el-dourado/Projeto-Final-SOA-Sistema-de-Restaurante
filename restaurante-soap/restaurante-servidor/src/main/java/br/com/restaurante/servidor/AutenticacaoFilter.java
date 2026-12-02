package br.com.restaurante.servidor;

import br.com.restaurante.aplicacao.UsuarioAutenticado;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.Principal;
import java.util.Base64;
import java.util.Optional;

public class AutenticacaoFilter implements Filter {
    private static final int TAMANHO_MAX_HEADER = 512;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        res.setHeader("Cache-Control", "no-store");
        res.setHeader("X-Content-Type-Options", "nosniff");

        // Permite leitura de ?wsdl sem credenciais (opcionalmente pode exigir tambem)
        if ("GET".equalsIgnoreCase(req.getMethod()) && req.getParameter("wsdl") != null) {
            chain.doFilter(req, res);
            return;
        }

        Optional<UsuarioAutenticado> usuario = autenticarBasic(req.getHeader("Authorization"));
        if (usuario.isEmpty()) {
            res.setHeader("WWW-Authenticate", "Basic realm=\"RestauranteSOAP\"");
            res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Credenciais invalidas ou ausentes.");
            return;
        }

        UsuarioAutenticado autenticado = usuario.get();
        HttpServletRequestWrapper wrapped = new HttpServletRequestWrapper(req) {
            @Override
            public Principal getUserPrincipal() {
                return autenticado::login;
            }

            @Override
            public boolean isUserInRole(String role) {
                return autenticado.papel().name().equalsIgnoreCase(role);
            }
        };

        wrapped.setAttribute("usuarioAutenticado", autenticado);
        chain.doFilter(wrapped, res);
    }

    private Optional<UsuarioAutenticado> autenticarBasic(String header) {
        if (header == null || !header.startsWith("Basic ") || header.length() > TAMANHO_MAX_HEADER) {
            return Optional.empty();
        }
        try {
            String base64 = header.substring(6).trim();
            String decoded = new String(Base64.getDecoder().decode(base64), StandardCharsets.UTF_8);
            int sep = decoded.indexOf(':');
            if (sep <= 0) {
                return Optional.empty();
            }
            String user = decoded.substring(0, sep);
            String pass = decoded.substring(sep + 1);
            return ContextoAplicacao.credenciais().autenticar(user, pass);
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }
}
