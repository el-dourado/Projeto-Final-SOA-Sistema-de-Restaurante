package br.com.restaurante.aplicacao;

import br.com.restaurante.dominio.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import static org.junit.jupiter.api.Assertions.*;

class AplicacaoRestauranteTest {
    private AplicacaoRestaurante app;

    @BeforeEach
    void setup() {
        app = new AplicacaoRestaurante(new RepositorioMemoria());
    }

    @Test
    void deveCriarMesaEImpedirNumeroDuplicado() {
        Mesa m1 = app.criarMesa(10, true);
        assertEquals(10, m1.numero());
        assertThrows(ConflitoNegocio.class, () -> app.criarMesa(10, true));
    }

    @Test
    void deveExecutarCicloCompletoDoPedidoPreservandoPrecoHistorico() {
        Mesa mesa = app.criarMesa(1, true);
        Categoria cat = app.criarCategoria("Bebidas", true);
        Produto suco = app.criarProduto(cat.id(), "Suco de Laranja", "Natural", "assets/suco.jpg",
                new BigDecimal("18.50"), "500ml", true);

        Pedido aberto = app.abrirPedido(mesa.id());
        assertEquals(StatusPedido.ABERTO, aberto.status());
        assertThrows(ConflitoNegocio.class, () -> app.abrirPedido(mesa.id()));

        Pedido comItem = app.adicionarItem(aberto.id(), suco.id(), 2);
        assertEquals(new BigDecimal("37.00"), comItem.total());

        // Altera preco do produto no catalogo; item ja lancado mantem preco historico
        app.atualizarProduto(suco.id(), cat.id(), "Suco de Laranja", "Natural", "assets/suco.jpg",
                new BigDecimal("25.00"), "500ml", true);
        Pedido consultado = app.consultarPedido(aberto.id());
        assertEquals(new BigDecimal("37.00"), consultado.total());

        Pedido fechado = app.fecharPedido(aberto.id());
        assertEquals(StatusPedido.FECHADO, fechado.status());
        assertThrows(ConflitoNegocio.class, () -> app.adicionarItem(aberto.id(), suco.id(), 1));
    }

    private static class RepositorioMemoria implements PortaPersistencia {
        private final AtomicLong seq = new AtomicLong(1);
        private final Map<Long, Mesa> mesas = new LinkedHashMap<>();
        private final Map<Long, Categoria> categorias = new LinkedHashMap<>();
        private final Map<Long, Produto> produtos = new LinkedHashMap<>();
        private final Map<Long, Pedido> pedidos = new LinkedHashMap<>();

        @Override public Mesa salvarMesa(Mesa m) { var n = new Mesa(seq.getAndIncrement(), m.numero(), m.ativa()); mesas.put(n.id(), n); return n; }
        @Override public Optional<Mesa> buscarMesaPorId(long id) { return Optional.ofNullable(mesas.get(id)); }
        @Override public Optional<Mesa> buscarMesaPorNumero(int num) { return mesas.values().stream().filter(m -> m.numero() == num).findFirst(); }
        @Override public List<Mesa> listarMesas() { return List.copyOf(mesas.values()); }
        @Override public Mesa atualizarMesa(Mesa m) { mesas.put(m.id(), m); return m; }
        @Override public void excluirMesa(long id) { mesas.remove(id); }

        @Override public Categoria salvarCategoria(Categoria c) { var n = new Categoria(seq.getAndIncrement(), c.nome(), c.ativa()); categorias.put(n.id(), n); return n; }
        @Override public Optional<Categoria> buscarCategoriaPorId(long id) { return Optional.ofNullable(categorias.get(id)); }
        @Override public Optional<Categoria> buscarCategoriaPorNome(String nome) { return categorias.values().stream().filter(c -> c.nome().equalsIgnoreCase(nome)).findFirst(); }
        @Override public List<Categoria> listarCategorias() { return List.copyOf(categorias.values()); }
        @Override public Categoria atualizarCategoria(Categoria c) { categorias.put(c.id(), c); return c; }
        @Override public void excluirCategoria(long id) { categorias.remove(id); }

        @Override public Produto salvarProduto(Produto p) { var n = new Produto(seq.getAndIncrement(), p.categoriaId(), p.nome(), p.descricao(), p.imagemPath(), p.preco(), p.porcao(), p.disponivel()); produtos.put(n.id(), n); return n; }
        @Override public Optional<Produto> buscarProdutoPorId(long id) { return Optional.ofNullable(produtos.get(id)); }
        @Override public List<Produto> listarProdutos() { return List.copyOf(produtos.values()); }
        @Override public List<Produto> listarProdutosPorCategoria(long catId) { return produtos.values().stream().filter(p -> p.categoriaId() == catId).toList(); }
        @Override public Produto atualizarProduto(Produto p) { produtos.put(p.id(), p); return p; }
        @Override public void excluirProduto(long id) { produtos.remove(id); }

        @Override public Pedido abrirPedido(long mesaId) { var p = new Pedido(seq.getAndIncrement(), mesaId, StatusPedido.ABERTO, LocalDateTime.now(), null, List.of()); pedidos.put(p.id(), p); return p; }
        @Override public Optional<Pedido> buscarPedidoPorId(long id) { return Optional.ofNullable(pedidos.get(id)); }
        @Override public Optional<Pedido> buscarPedidoAbertoPorMesa(long mesaId) { return pedidos.values().stream().filter(p -> p.mesaId() == mesaId && p.status() == StatusPedido.ABERTO).findFirst(); }
        @Override public List<Pedido> listarPedidos() { return List.copyOf(pedidos.values()); }
        @Override public List<Pedido> listarPedidosPorMesa(long mesaId) { return pedidos.values().stream().filter(p -> p.mesaId() == mesaId).toList(); }
        @Override public Pedido adicionarItem(long pedidoId, ItemPedido item) {
            Pedido p = pedidos.get(pedidoId);
            List<ItemPedido> itens = new ArrayList<>(p.itens());
            itens.add(new ItemPedido(seq.getAndIncrement(), pedidoId, item.produtoId(), item.nomeProduto(), item.precoUnitario(), item.quantidade()));
            Pedido novo = new Pedido(p.id(), p.mesaId(), p.status(), p.abertoEm(), p.fechadoEm(), itens);
            pedidos.put(pedidoId, novo);
            return novo;
        }
        @Override public Pedido atualizarQuantidadeItem(long pedidoId, long itemId, int novaQtd) {
            Pedido p = pedidos.get(pedidoId);
            List<ItemPedido> itens = p.itens().stream().map(i -> i.id() == itemId ? new ItemPedido(i.id(), i.pedidoId(), i.produtoId(), i.nomeProduto(), i.precoUnitario(), novaQtd) : i).toList();
            Pedido novo = new Pedido(p.id(), p.mesaId(), p.status(), p.abertoEm(), p.fechadoEm(), itens);
            pedidos.put(pedidoId, novo);
            return novo;
        }
        @Override public Pedido removerItem(long pedidoId, long itemId) {
            Pedido p = pedidos.get(pedidoId);
            List<ItemPedido> itens = p.itens().stream().filter(i -> i.id() != itemId).toList();
            Pedido novo = new Pedido(p.id(), p.mesaId(), p.status(), p.abertoEm(), p.fechadoEm(), itens);
            pedidos.put(pedidoId, novo);
            return novo;
        }
        @Override public Pedido atualizarStatusPedido(long pedidoId, StatusPedido st) {
            Pedido p = pedidos.get(pedidoId);
            Pedido novo = new Pedido(p.id(), p.mesaId(), st, p.abertoEm(), LocalDateTime.now(), p.itens());
            pedidos.put(pedidoId, novo);
            return novo;
        }
    }
}
