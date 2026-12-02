package br.com.restaurante.servidor;

import br.com.restaurante.aplicacao.AplicacaoRestaurante;
import br.com.restaurante.dominio.Categoria;
import br.com.restaurante.dominio.Produto;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.*;

public class CardapioBffServlet extends HttpServlet {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("application/json; charset=UTF-8");
        res.setHeader("Access-Control-Allow-Origin", "*");
        res.setHeader("X-Content-Type-Options", "nosniff");

        AplicacaoRestaurante app = ContextoAplicacao.aplicacao();
        List<Categoria> categoriasAtivas = app.listarCategorias().stream()
                .filter(Categoria::ativa)
                .toList();
        List<Produto> produtosDisponiveis = app.listarProdutos().stream()
                .filter(Produto::disponivel)
                .toList();

        List<Map<String, Object>> secoes = new ArrayList<>();
        for (Categoria c : categoriasAtivas) {
            List<Map<String, Object>> itens = produtosDisponiveis.stream()
                    .filter(p -> p.categoriaId() == c.id())
                    .map(p -> {
                        Map<String, Object> m = new LinkedHashMap<>();
                        m.put("id", p.id());
                        m.put("nome", p.nome());
                        m.put("descricao", p.descricao());
                        m.put("imagemPath", p.imagemPath());
                        m.put("preco", p.preco());
                        m.put("porcao", p.porcao());
                        return m;
                    })
                    .toList();
            Map<String, Object> secao = new LinkedHashMap<>();
            secao.put("categoriaId", c.id());
            secao.put("categoria", c.nome());
            secao.put("produtos", itens);
            secoes.add(secao);
        }

        Map<String, Object> payload = new LinkedHashMap<>();
        String mesa = req.getParameter("mesa");
        if (mesa != null && !mesa.isBlank()) {
            payload.put("mesa", mesa.trim());
        }
        payload.put("cardapio", secoes);

        res.getWriter().write(gson.toJson(payload));
    }
}
