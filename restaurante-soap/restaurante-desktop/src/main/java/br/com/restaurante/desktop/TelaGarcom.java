package br.com.restaurante.desktop;

import br.com.restaurante.contratos.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaGarcom extends Janela {
    private record OpcaoMesa(long id, int numero) {
        @Override public String toString() { return "Mesa " + numero + " (ID " + id + ")"; }
    }
    private record OpcaoProduto(long id, String nome, String preco) {
        @Override public String toString() { return nome + " - R$ " + preco; }
    }

    private final JComboBox<OpcaoMesa> cmbMesas = new JComboBox<>();
    private final JComboBox<OpcaoProduto> cmbProdutos = new JComboBox<>();
    private final JSpinner spnQtd = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
    private final JLabel lblPedido = new JLabel("Nenhum pedido aberto na mesa");
    private final DefaultTableModel modeloItens = new DefaultTableModel(
            new String[]{"Item ID", "Produto", "Preco Unit.", "Qtd", "Subtotal"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable tabelaItens = new JTable(modeloItens);
    private PedidoDto pedidoAtual;

    public TelaGarcom(ConexaoSoap conexao) {
        super("Restaurante SOA - Atendimento Garcom", conexao);

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnAbrir = new JButton("Abrir Pedido");
        JButton btnFechar = new JButton("Fechar Pedido");
        JButton btnCancelar = new JButton("Cancelar Pedido");

        topo.add(new JLabel("Mesa:"));
        topo.add(cmbMesas);
        topo.add(btnAtualizar);
        topo.add(btnAbrir);
        topo.add(btnFechar);
        topo.add(btnCancelar);

        JPanel barraItens = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton btnAdicionar = new JButton("Adicionar Item");
        JButton btnRemover = new JButton("Remover Item Selecionado");
        barraItens.add(new JLabel("Produto:"));
        barraItens.add(cmbProdutos);
        barraItens.add(new JLabel("Qtd:"));
        barraItens.add(spnQtd);
        barraItens.add(btnAdicionar);
        barraItens.add(btnRemover);

        JPanel centro = new JPanel(new BorderLayout(6, 6));
        centro.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        lblPedido.setFont(lblPedido.getFont().deriveFont(Font.BOLD, 14f));
        centro.add(lblPedido, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabelaItens), BorderLayout.CENTER);
        centro.add(barraItens, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);

        btnAtualizar.addActionListener(e -> carregarDadosIniciais());
        cmbMesas.addActionListener(e -> consultarPedidoDaMesa());

        btnAbrir.addActionListener(e -> {
            OpcaoMesa mesa = (OpcaoMesa) cmbMesas.getSelectedItem();
            if (mesa == null) return;
            executarRemoto("Abrindo pedido...", () -> {
                AbrirPedidoRequest req = new AbrirPedidoRequest();
                req.setMesaId(mesa.id());
                return conexao.pedidos().abrirPedido(req).getPedido();
            }, this::exibirPedido);
        });

        btnAdicionar.addActionListener(e -> {
            if (pedidoAtual == null) {
                JOptionPane.showMessageDialog(this, "Abra um pedido na mesa antes de adicionar itens.");
                return;
            }
            OpcaoProduto prod = (OpcaoProduto) cmbProdutos.getSelectedItem();
            if (prod == null) return;
            int qtd = (Integer) spnQtd.getValue();
            long pedidoId = pedidoAtual.getId();
            executarRemoto("Adicionando item...", () -> {
                AdicionarItemRequest req = new AdicionarItemRequest();
                req.setPedidoId(pedidoId);
                req.setProdutoId(prod.id());
                req.setQuantidade(qtd);
                return conexao.pedidos().adicionarItem(req).getPedido();
            }, this::exibirPedido);
        });

        btnRemover.addActionListener(e -> {
            int row = tabelaItens.getSelectedRow();
            if (pedidoAtual == null || row < 0) return;
            long itemId = ((Number) modeloItens.getValueAt(row, 0)).longValue();
            long pedidoId = pedidoAtual.getId();
            executarRemoto("Removendo item...", () -> {
                RemoverItemRequest req = new RemoverItemRequest();
                req.setPedidoId(pedidoId);
                req.setItemId(itemId);
                return conexao.pedidos().removerItem(req).getPedido();
            }, this::exibirPedido);
        });

        btnFechar.addActionListener(e -> {
            if (pedidoAtual == null) return;
            long pedidoId = pedidoAtual.getId();
            executarRemoto("Fechando pedido...", () -> {
                FecharPedidoRequest req = new FecharPedidoRequest();
                req.setPedidoId(pedidoId);
                return conexao.pedidos().fecharPedido(req).getPedido();
            }, this::exibirPedido);
        });

        btnCancelar.addActionListener(e -> {
            if (pedidoAtual == null) return;
            long pedidoId = pedidoAtual.getId();
            executarRemoto("Cancelando pedido...", () -> {
                CancelarPedidoRequest req = new CancelarPedidoRequest();
                req.setPedidoId(pedidoId);
                return conexao.pedidos().cancelarPedido(req).getPedido();
            }, this::exibirPedido);
        });

        carregarDadosIniciais();
    }

    private void carregarDadosIniciais() {
        executarRemoto("Carregando mesas e produtos...", () -> {
            List<MesaDto> mesas = conexao.mesas().listarMesas(new ListarMesasRequest()).getMesas();
            List<ProdutoDto> prods = conexao.produtos().listarProdutos(new ListarProdutosRequest()).getProdutos();
            return new Object[]{mesas, prods};
        }, res -> {
            @SuppressWarnings("unchecked") List<MesaDto> mesas = (List<MesaDto>) res[0];
            @SuppressWarnings("unchecked") List<ProdutoDto> prods = (List<ProdutoDto>) res[1];
            cmbMesas.removeAllItems();
            for (MesaDto m : mesas) {
                if (m.isAtiva()) cmbMesas.addItem(new OpcaoMesa(m.getId(), m.getNumero()));
            }
            cmbProdutos.removeAllItems();
            for (ProdutoDto p : prods) {
                if (p.isDisponivel()) cmbProdutos.addItem(new OpcaoProduto(p.getId(), p.getNome(), p.getPreco()));
            }
            consultarPedidoDaMesa();
        });
    }

    private void consultarPedidoDaMesa() {
        OpcaoMesa mesa = (OpcaoMesa) cmbMesas.getSelectedItem();
        if (mesa == null) return;
        executarRemoto("Consultando pedido da mesa...", () -> {
            ListarPedidosPorMesaRequest req = new ListarPedidosPorMesaRequest();
            req.setMesaId(mesa.id());
            List<PedidoDto> pedidos = conexao.pedidos().listarPedidosPorMesa(req).getPedidos();
            return pedidos.stream().filter(p -> "ABERTO".equalsIgnoreCase(p.getStatus())).findFirst().orElse(null);
        }, this::exibirPedido);
    }

    private void exibirPedido(PedidoDto pedido) {
        this.pedidoAtual = pedido;
        modeloItens.setRowCount(0);
        if (pedido == null) {
            lblPedido.setText("Nenhum pedido aberto para a mesa selecionada.");
            return;
        }
        lblPedido.setText("Pedido #" + pedido.getId() + " | Status: " + pedido.getStatus() + " | Total: R$ " + pedido.getTotal());
        for (ItemPedidoDto i : pedido.getItens()) {
            modeloItens.addRow(new Object[]{i.getId(), i.getNomeProduto(), i.getPrecoUnitario(), i.getQuantidade(), i.getSubtotal()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ConexaoSoap conexao = solicitarLogin("Login Garcom (SOAP)", "garcom", "garcom123456");
            if (conexao != null) {
                new TelaGarcom(conexao).setVisible(true);
            }
        });
    }
}
