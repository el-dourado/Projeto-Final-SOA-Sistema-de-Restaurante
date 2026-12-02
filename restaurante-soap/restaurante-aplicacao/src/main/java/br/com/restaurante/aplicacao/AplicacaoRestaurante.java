package br.com.restaurante.aplicacao;

import br.com.restaurante.dominio.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class AplicacaoRestaurante {
    private final PortaPersistencia persistencia;

    public AplicacaoRestaurante(PortaPersistencia persistencia) {
        this.persistencia = Objects.requireNonNull(persistencia, "PortaPersistencia e obrigatoria");
    }

    // ==================== MESAS ====================
    public Mesa criarMesa(int numero, boolean ativa) {
        if (numero <= 0) {
            throw new ErroValidacao("Numero da mesa deve ser maior que zero.");
        }
        persistencia.buscarMesaPorNumero(numero).ifPresent(m -> {
            throw new ConflitoNegocio("Ja existe mesa cadastrada com o numero " + numero + ".");
        });
        return persistencia.salvarMesa(new Mesa(0, numero, ativa));
    }

    public Mesa consultarMesa(long id) {
        return persistencia.buscarMesaPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Mesa nao encontrada: id=" + id));
    }

    public List<Mesa> listarMesas() {
        return persistencia.listarMesas();
    }

    public Mesa atualizarMesa(long id, int numero, boolean ativa) {
        consultarMesa(id);
        if (numero <= 0) {
            throw new ErroValidacao("Numero da mesa deve ser maior que zero.");
        }
        persistencia.buscarMesaPorNumero(numero).ifPresent(existente -> {
            if (existente.id() != id) {
                throw new ConflitoNegocio("Ja existe outra mesa com o numero " + numero + ".");
            }
        });
        return persistencia.atualizarMesa(new Mesa(id, numero, ativa));
    }

    public void excluirMesa(long id) {
        consultarMesa(id);
        if (persistencia.buscarPedidoAbertoPorMesa(id).isPresent()) {
            throw new ConflitoNegocio("Nao e possivel excluir mesa com pedido aberto.");
        }
        persistencia.excluirMesa(id);
    }

    // ==================== CATEGORIAS ====================
    public Categoria criarCategoria(String nome, boolean ativa) {
        if (nome == null || nome.isBlank()) {
            throw new ErroValidacao("Nome da categoria e obrigatorio.");
        }
        persistencia.buscarCategoriaPorNome(nome.trim()).ifPresent(c -> {
            throw new ConflitoNegocio("Ja existe categoria com o nome '" + nome.trim() + "'.");
        });
        return persistencia.salvarCategoria(new Categoria(0, nome.trim(), ativa));
    }

    public Categoria consultarCategoria(long id) {
        return persistencia.buscarCategoriaPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Categoria nao encontrada: id=" + id));
    }

    public List<Categoria> listarCategorias() {
        return persistencia.listarCategorias();
    }

    public Categoria atualizarCategoria(long id, String nome, boolean ativa) {
        consultarCategoria(id);
        if (nome == null || nome.isBlank()) {
            throw new ErroValidacao("Nome da categoria e obrigatorio.");
        }
        persistencia.buscarCategoriaPorNome(nome.trim()).ifPresent(existente -> {
            if (existente.id() != id) {
                throw new ConflitoNegocio("Ja existe outra categoria com o nome '" + nome.trim() + "'.");
            }
        });
        return persistencia.atualizarCategoria(new Categoria(id, nome.trim(), ativa));
    }

    public void excluirCategoria(long id) {
        consultarCategoria(id);
        if (!persistencia.listarProdutosPorCategoria(id).isEmpty()) {
            throw new ConflitoNegocio("Nao e possivel excluir categoria que possui produtos vinculados.");
        }
        persistencia.excluirCategoria(id);
    }

    // ==================== PRODUTOS ====================
    public Produto criarProduto(
            long categoriaId,
            String nome,
            String descricao,
            String imagemPath,
            BigDecimal preco,
            String porcao,
            boolean disponivel) {
        validarProduto(categoriaId, nome, preco);
        return persistencia.salvarProduto(
                new Produto(0, categoriaId, nome, descricao, imagemPath, preco, porcao, disponivel));
    }

    public Produto consultarProduto(long id) {
        return persistencia.buscarProdutoPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Produto nao encontrado: id=" + id));
    }

    public List<Produto> listarProdutos() {
        return persistencia.listarProdutos();
    }

    public List<Produto> listarProdutosPorCategoria(long categoriaId) {
        consultarCategoria(categoriaId);
        return persistencia.listarProdutosPorCategoria(categoriaId);
    }

    public Produto atualizarProduto(
            long id,
            long categoriaId,
            String nome,
            String descricao,
            String imagemPath,
            BigDecimal preco,
            String porcao,
            boolean disponivel) {
        consultarProduto(id);
        validarProduto(categoriaId, nome, preco);
        return persistencia.atualizarProduto(
                new Produto(id, categoriaId, nome, descricao, imagemPath, preco, porcao, disponivel));
    }

    public void excluirProduto(long id) {
        consultarProduto(id);
        persistencia.excluirProduto(id);
    }

    private void validarProduto(long categoriaId, String nome, BigDecimal preco) {
        Categoria categoria = consultarCategoria(categoriaId);
        if (!categoria.ativa()) {
            throw new ConflitoNegocio("A categoria selecionada esta inativa.");
        }
        if (nome == null || nome.isBlank()) {
            throw new ErroValidacao("Nome do produto e obrigatorio.");
        }
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ErroValidacao("Preco do produto deve ser maior que zero.");
        }
    }

    // ==================== PEDIDOS ====================
    public Pedido abrirPedido(long mesaId) {
        Mesa mesa = consultarMesa(mesaId);
        if (!mesa.ativa()) {
            throw new ConflitoNegocio("Nao e possivel abrir pedido para mesa inativa.");
        }
        if (persistencia.buscarPedidoAbertoPorMesa(mesaId).isPresent()) {
            throw new ConflitoNegocio("A mesa " + mesa.numero() + " ja possui um pedido aberto.");
        }
        return persistencia.abrirPedido(mesaId);
    }

    public Pedido consultarPedido(long id) {
        return persistencia.buscarPedidoPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Pedido nao encontrado: id=" + id));
    }

    public List<Pedido> listarPedidos() {
        return persistencia.listarPedidos();
    }

    public List<Pedido> listarPedidosPorMesa(long mesaId) {
        consultarMesa(mesaId);
        return persistencia.listarPedidosPorMesa(mesaId);
    }

    public Pedido adicionarItem(long pedidoId, long produtoId, int quantidade) {
        Pedido pedido = consultarPedido(pedidoId);
        if (pedido.status() != StatusPedido.ABERTO) {
            throw new ConflitoNegocio("Somente pedidos abertos podem receber itens.");
        }
        if (quantidade <= 0) {
            throw new ErroValidacao("Quantidade deve ser maior que zero.");
        }
        Produto produto = consultarProduto(produtoId);
        if (!produto.disponivel()) {
            throw new ConflitoNegocio("Produto indisponivel no cardapio: " + produto.nome());
        }
        // Congela o nome e o preco historico do produto no momento da inclusao
        ItemPedido item = new ItemPedido(0, pedidoId, produto.id(), produto.nome(), produto.preco(), quantidade);
        return persistencia.adicionarItem(pedidoId, item);
    }

    public Pedido atualizarQuantidadeItem(long pedidoId, long itemId, int novaQuantidade) {
        Pedido pedido = consultarPedido(pedidoId);
        if (pedido.status() != StatusPedido.ABERTO) {
            throw new ConflitoNegocio("Somente pedidos abertos podem ter itens alterados.");
        }
        if (novaQuantidade <= 0) {
            throw new ErroValidacao("Nova quantidade deve ser maior que zero.");
        }
        return persistencia.atualizarQuantidadeItem(pedidoId, itemId, novaQuantidade);
    }

    public Pedido removerItem(long pedidoId, long itemId) {
        Pedido pedido = consultarPedido(pedidoId);
        if (pedido.status() != StatusPedido.ABERTO) {
            throw new ConflitoNegocio("Somente pedidos abertos podem ter itens removidos.");
        }
        return persistencia.removerItem(pedidoId, itemId);
    }

    public Pedido fecharPedido(long pedidoId) {
        Pedido pedido = consultarPedido(pedidoId);
        if (pedido.status() != StatusPedido.ABERTO) {
            throw new ConflitoNegocio("Somente pedidos abertos podem ser fechados.");
        }
        if (pedido.itens().isEmpty()) {
            throw new ConflitoNegocio("Nao e possivel fechar um pedido sem itens.");
        }
        return persistencia.atualizarStatusPedido(pedidoId, StatusPedido.FECHADO);
    }

    public Pedido cancelarPedido(long pedidoId) {
        Pedido pedido = consultarPedido(pedidoId);
        if (pedido.status() != StatusPedido.ABERTO) {
            throw new ConflitoNegocio("Somente pedidos abertos podem ser cancelados.");
        }
        return persistencia.atualizarStatusPedido(pedidoId, StatusPedido.CANCELADO);
    }
}
