package br.com.restaurante.aplicacao;

import br.com.restaurante.dominio.*;
import java.util.List;
import java.util.Optional;

public interface PortaPersistencia {
    // Mesas
    Mesa salvarMesa(Mesa mesa);
    Optional<Mesa> buscarMesaPorId(long id);
    Optional<Mesa> buscarMesaPorNumero(int numero);
    List<Mesa> listarMesas();
    Mesa atualizarMesa(Mesa mesa);
    void excluirMesa(long id);

    // Categorias
    Categoria salvarCategoria(Categoria categoria);
    Optional<Categoria> buscarCategoriaPorId(long id);
    Optional<Categoria> buscarCategoriaPorNome(String nome);
    List<Categoria> listarCategorias();
    Categoria atualizarCategoria(Categoria categoria);
    void excluirCategoria(long id);

    // Produtos
    Produto salvarProduto(Produto produto);
    Optional<Produto> buscarProdutoPorId(long id);
    List<Produto> listarProdutos();
    List<Produto> listarProdutosPorCategoria(long categoriaId);
    Produto atualizarProduto(Produto produto);
    void excluirProduto(long id);

    // Pedidos e Itens
    Pedido abrirPedido(long mesaId);
    Optional<Pedido> buscarPedidoPorId(long id);
    Optional<Pedido> buscarPedidoAbertoPorMesa(long mesaId);
    List<Pedido> listarPedidos();
    List<Pedido> listarPedidosPorMesa(long mesaId);
    Pedido adicionarItem(long pedidoId, ItemPedido item);
    Pedido atualizarQuantidadeItem(long pedidoId, long itemId, int novaQuantidade);
    Pedido removerItem(long pedidoId, long itemId);
    Pedido atualizarStatusPedido(long pedidoId, StatusPedido novoStatus);
}
