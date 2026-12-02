package br.com.restaurante.infraestrutura;

import br.com.restaurante.aplicacao.PortaPersistencia;
import br.com.restaurante.aplicacao.RecursoNaoEncontrado;
import br.com.restaurante.dominio.*;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepositorioJdbc implements PortaPersistencia {
    private final Banco banco;

    public RepositorioJdbc(Banco banco) {
        this.banco = banco;
    }

    // ==================== MESAS ====================
    @Override
    public Mesa salvarMesa(Mesa mesa) {
        String sql = "INSERT INTO mesas (numero, ativa) VALUES (?, ?)";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, mesa.numero());
            ps.setBoolean(2, mesa.ativa());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return new Mesa(rs.getLong(1), mesa.numero(), mesa.ativa());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar mesa", e);
        }
    }

    @Override
    public Optional<Mesa> buscarMesaPorId(long id) {
        String sql = "SELECT id, numero, ativa FROM mesas WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapMesa(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar mesa por id", e);
        }
    }

    @Override
    public Optional<Mesa> buscarMesaPorNumero(int numero) {
        String sql = "SELECT id, numero, ativa FROM mesas WHERE numero = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapMesa(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar mesa por numero", e);
        }
    }

    @Override
    public List<Mesa> listarMesas() {
        String sql = "SELECT id, numero, ativa FROM mesas ORDER BY numero";
        List<Mesa> lista = new ArrayList<>();
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapMesa(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar mesas", e);
        }
    }

    @Override
    public Mesa atualizarMesa(Mesa mesa) {
        String sql = "UPDATE mesas SET numero = ?, ativa = ? WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, mesa.numero());
            ps.setBoolean(2, mesa.ativa());
            ps.setLong(3, mesa.id());
            ps.executeUpdate();
            return mesa;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar mesa", e);
        }
    }

    @Override
    public void excluirMesa(long id) {
        String sql = "DELETE FROM mesas WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir mesa", e);
        }
    }

    private Mesa mapMesa(ResultSet rs) throws SQLException {
        return new Mesa(rs.getLong("id"), rs.getInt("numero"), rs.getBoolean("ativa"));
    }

    // ==================== CATEGORIAS ====================
    @Override
    public Categoria salvarCategoria(Categoria categoria) {
        String sql = "INSERT INTO categorias (nome, ativa) VALUES (?, ?)";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, categoria.nome());
            ps.setBoolean(2, categoria.ativa());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return new Categoria(rs.getLong(1), categoria.nome(), categoria.ativa());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar categoria", e);
        }
    }

    @Override
    public Optional<Categoria> buscarCategoriaPorId(long id) {
        String sql = "SELECT id, nome, ativa FROM categorias WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapCategoria(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar categoria por id", e);
        }
    }

    @Override
    public Optional<Categoria> buscarCategoriaPorNome(String nome) {
        String sql = "SELECT id, nome, ativa FROM categorias WHERE LOWER(nome) = LOWER(?)";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapCategoria(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar categoria por nome", e);
        }
    }

    @Override
    public List<Categoria> listarCategorias() {
        String sql = "SELECT id, nome, ativa FROM categorias ORDER BY nome";
        List<Categoria> lista = new ArrayList<>();
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapCategoria(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar categorias", e);
        }
    }

    @Override
    public Categoria atualizarCategoria(Categoria categoria) {
        String sql = "UPDATE categorias SET nome = ?, ativa = ? WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, categoria.nome());
            ps.setBoolean(2, categoria.ativa());
            ps.setLong(3, categoria.id());
            ps.executeUpdate();
            return categoria;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar categoria", e);
        }
    }

    @Override
    public void excluirCategoria(long id) {
        String sql = "DELETE FROM categorias WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir categoria", e);
        }
    }

    private Categoria mapCategoria(ResultSet rs) throws SQLException {
        return new Categoria(rs.getLong("id"), rs.getString("nome"), rs.getBoolean("ativa"));
    }

    // ==================== PRODUTOS ====================
    @Override
    public Produto salvarProduto(Produto p) {
        String sql = "INSERT INTO produtos (categoria_id, nome, descricao, imagem_path, preco, porcao, disponivel) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, p.categoriaId());
            ps.setString(2, p.nome());
            ps.setString(3, p.descricao());
            ps.setString(4, p.imagemPath());
            ps.setBigDecimal(5, p.preco());
            ps.setString(6, p.porcao());
            ps.setBoolean(7, p.disponivel());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return new Produto(rs.getLong(1), p.categoriaId(), p.nome(), p.descricao(),
                        p.imagemPath(), p.preco(), p.porcao(), p.disponivel());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar produto", e);
        }
    }

    @Override
    public Optional<Produto> buscarProdutoPorId(long id) {
        String sql = "SELECT id, categoria_id, nome, descricao, imagem_path, preco, porcao, disponivel FROM produtos WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapProduto(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto por id", e);
        }
    }

    @Override
    public List<Produto> listarProdutos() {
        String sql = "SELECT id, categoria_id, nome, descricao, imagem_path, preco, porcao, disponivel FROM produtos ORDER BY nome";
        List<Produto> lista = new ArrayList<>();
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapProduto(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos", e);
        }
    }

    @Override
    public List<Produto> listarProdutosPorCategoria(long categoriaId) {
        String sql = "SELECT id, categoria_id, nome, descricao, imagem_path, preco, porcao, disponivel FROM produtos WHERE categoria_id = ? ORDER BY nome";
        List<Produto> lista = new ArrayList<>();
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, categoriaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapProduto(rs));
                }
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos por categoria", e);
        }
    }

    @Override
    public Produto atualizarProduto(Produto p) {
        String sql = "UPDATE produtos SET categoria_id = ?, nome = ?, descricao = ?, imagem_path = ?, preco = ?, porcao = ?, disponivel = ? WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, p.categoriaId());
            ps.setString(2, p.nome());
            ps.setString(3, p.descricao());
            ps.setString(4, p.imagemPath());
            ps.setBigDecimal(5, p.preco());
            ps.setString(6, p.porcao());
            ps.setBoolean(7, p.disponivel());
            ps.setLong(8, p.id());
            ps.executeUpdate();
            return p;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto", e);
        }
    }

    @Override
    public void excluirProduto(long id) {
        String sql = "DELETE FROM produtos WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir produto", e);
        }
    }

    private Produto mapProduto(ResultSet rs) throws SQLException {
        return new Produto(
                rs.getLong("id"),
                rs.getLong("categoria_id"),
                rs.getString("nome"),
                rs.getString("descricao"),
                rs.getString("imagem_path"),
                rs.getBigDecimal("preco"),
                rs.getString("porcao"),
                rs.getBoolean("disponivel")
        );
    }

    // ==================== PEDIDOS ====================
    @Override
    public Pedido abrirPedido(long mesaId) {
        String sql = "INSERT INTO pedidos (mesa_id, status, aberto_em) VALUES (?, ?, ?)";
        LocalDateTime agora = LocalDateTime.now();
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, mesaId);
            ps.setString(2, StatusPedido.ABERTO.name());
            ps.setTimestamp(3, Timestamp.valueOf(agora));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return new Pedido(rs.getLong(1), mesaId, StatusPedido.ABERTO, agora, null, List.of());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao abrir pedido", e);
        }
    }

    @Override
    public Optional<Pedido> buscarPedidoPorId(long id) {
        String sql = "SELECT id, mesa_id, status, aberto_em, fechado_em FROM pedidos WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                List<ItemPedido> itens = listarItensDoPedido(c, id);
                return Optional.of(mapPedido(rs, itens));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar pedido", e);
        }
    }

    @Override
    public Optional<Pedido> buscarPedidoAbertoPorMesa(long mesaId) {
        String sql = "SELECT id, mesa_id, status, aberto_em, fechado_em FROM pedidos WHERE mesa_id = ? AND status = 'ABERTO' ORDER BY id DESC LIMIT 1";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, mesaId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                long pedidoId = rs.getLong("id");
                return Optional.of(mapPedido(rs, listarItensDoPedido(c, pedidoId)));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar pedido aberto por mesa", e);
        }
    }

    @Override
    public List<Pedido> listarPedidos() {
        String sql = "SELECT id, mesa_id, status, aberto_em, fechado_em FROM pedidos ORDER BY id DESC";
        List<Pedido> lista = new ArrayList<>();
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                long pedidoId = rs.getLong("id");
                lista.add(mapPedido(rs, listarItensDoPedido(c, pedidoId)));
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar pedidos", e);
        }
    }

    @Override
    public List<Pedido> listarPedidosPorMesa(long mesaId) {
        String sql = "SELECT id, mesa_id, status, aberto_em, fechado_em FROM pedidos WHERE mesa_id = ? ORDER BY id DESC";
        List<Pedido> lista = new ArrayList<>();
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, mesaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    long pedidoId = rs.getLong("id");
                    lista.add(mapPedido(rs, listarItensDoPedido(c, pedidoId)));
                }
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar pedidos por mesa", e);
        }
    }

    @Override
    public Pedido adicionarItem(long pedidoId, ItemPedido item) {
        String sql = "INSERT INTO itens_pedido (pedido_id, produto_id, nome_produto, preco_unitario, quantidade) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, pedidoId);
            ps.setLong(2, item.produtoId());
            ps.setString(3, item.nomeProduto());
            ps.setBigDecimal(4, item.precoUnitario());
            ps.setInt(5, item.quantidade());
            ps.executeUpdate();
            return buscarPedidoPorId(pedidoId)
                    .orElseThrow(() -> new RecursoNaoEncontrado("Pedido nao encontrado: " + pedidoId));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar item ao pedido", e);
        }
    }

    @Override
    public Pedido atualizarQuantidadeItem(long pedidoId, long itemId, int novaQuantidade) {
        String sql = "UPDATE itens_pedido SET quantidade = ? WHERE id = ? AND pedido_id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, novaQuantidade);
            ps.setLong(2, itemId);
            ps.setLong(3, pedidoId);
            int linhas = ps.executeUpdate();
            if (linhas == 0) {
                throw new RecursoNaoEncontrado("Item nao encontrado no pedido: itemId=" + itemId);
            }
            return buscarPedidoPorId(pedidoId)
                    .orElseThrow(() -> new RecursoNaoEncontrado("Pedido nao encontrado: " + pedidoId));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar quantidade do item", e);
        }
    }

    @Override
    public Pedido removerItem(long pedidoId, long itemId) {
        String sql = "DELETE FROM itens_pedido WHERE id = ? AND pedido_id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            ps.setLong(2, pedidoId);
            int linhas = ps.executeUpdate();
            if (linhas == 0) {
                throw new RecursoNaoEncontrado("Item nao encontrado no pedido: itemId=" + itemId);
            }
            return buscarPedidoPorId(pedidoId)
                    .orElseThrow(() -> new RecursoNaoEncontrado("Pedido nao encontrado: " + pedidoId));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover item do pedido", e);
        }
    }

    @Override
    public Pedido atualizarStatusPedido(long pedidoId, StatusPedido novoStatus) {
        String sql = "UPDATE pedidos SET status = ?, fechado_em = ? WHERE id = ?";
        try (Connection c = banco.abrirConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, novoStatus.name());
            ps.setTimestamp(2, novoStatus == StatusPedido.ABERTO ? null : Timestamp.valueOf(LocalDateTime.now()));
            ps.setLong(3, pedidoId);
            ps.executeUpdate();
            return buscarPedidoPorId(pedidoId)
                    .orElseThrow(() -> new RecursoNaoEncontrado("Pedido nao encontrado: " + pedidoId));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar status do pedido", e);
        }
    }

    private List<ItemPedido> listarItensDoPedido(Connection c, long pedidoId) throws SQLException {
        String sql = "SELECT id, pedido_id, produto_id, nome_produto, preco_unitario, quantidade FROM itens_pedido WHERE pedido_id = ? ORDER BY id";
        List<ItemPedido> itens = new ArrayList<>();
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, pedidoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    itens.add(new ItemPedido(
                            rs.getLong("id"),
                            rs.getLong("pedido_id"),
                            rs.getLong("produto_id"),
                            rs.getString("nome_produto"),
                            rs.getBigDecimal("preco_unitario"),
                            rs.getInt("quantidade")
                    ));
                }
            }
        }
        return itens;
    }

    private Pedido mapPedido(ResultSet rs, List<ItemPedido> itens) throws SQLException {
        Timestamp aberto = rs.getTimestamp("aberto_em");
        Timestamp fechado = rs.getTimestamp("fechado_em");
        return new Pedido(
                rs.getLong("id"),
                rs.getLong("mesa_id"),
                StatusPedido.valueOf(rs.getString("status")),
                aberto != null ? aberto.toLocalDateTime() : LocalDateTime.now(),
                fechado != null ? fechado.toLocalDateTime() : null,
                itens
        );
    }
}
