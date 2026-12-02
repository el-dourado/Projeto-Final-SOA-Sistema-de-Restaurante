package br.com.restaurante.desktop;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public abstract class CadastroPanel<T, E> extends JPanel {
    protected final Janela janela;
    protected final JPanel formulario = new JPanel(new GridBagLayout());
    protected final DefaultTableModel modelo;
    protected final JTable tabela;
    protected List<T> registros = new ArrayList<>();
    protected long idSelecionado = 0;

    protected CadastroPanel(Janela janela, String[] colunas) {
        super(new BorderLayout(10, 10));
        this.janela = janela;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        this.modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.tabela = new JTable(modelo);
        this.tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabela.getSelectedRow() >= 0 && tabela.getSelectedRow() < registros.size()) {
                T item = registros.get(tabela.getSelectedRow());
                idSelecionado = extrairId(item);
                preencherFormulario(item);
            }
        });

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnNovo = new JButton("Novo");
        JButton btnSalvar = new JButton("Salvar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnAtualizar = new JButton("Atualizar Lista");

        btnNovo.addActionListener(e -> iniciarNovo());
        btnSalvar.addActionListener(e -> {
            try {
                E entrada = lerFormulario();
                long id = idSelecionado;
                janela.executarRemoto("Salvando registro...", () -> {
                    salvar(id, entrada);
                    return listar();
                }, this::exibirLista);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Validacao", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnExcluir.addActionListener(e -> {
            if (idSelecionado <= 0) {
                JOptionPane.showMessageDialog(this, "Selecione um registro para excluir.");
                return;
            }
            long id = idSelecionado;
            janela.executarRemoto("Excluindo registro...", () -> {
                excluir(id);
                return listar();
            }, lista -> {
                iniciarNovo();
                exibirLista(lista);
            });
        });
        btnAtualizar.addActionListener(e -> carregar());

        botoes.add(btnNovo);
        botoes.add(btnSalvar);
        botoes.add(btnExcluir);
        botoes.add(btnAtualizar);

        JPanel topo = new JPanel(new BorderLayout(8, 8));
        topo.add(formulario, BorderLayout.CENTER);
        topo.add(botoes, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    public void carregar() {
        janela.executarRemoto("Carregando registros...", this::listar, this::exibirLista);
    }

    protected void iniciarNovo() {
        idSelecionado = 0;
        tabela.clearSelection();
        limparFormulario();
    }

    protected void exibirLista(List<T> lista) {
        this.registros = new ArrayList<>(lista);
        modelo.setRowCount(0);
        for (T item : lista) {
            modelo.addRow(paraLinha(item));
        }
    }

    protected abstract long extrairId(T item);
    protected abstract Object[] paraLinha(T item);
    protected abstract void preencherFormulario(T item);
    protected abstract void limparFormulario();
    protected abstract E lerFormulario();
    protected abstract List<T> listar() throws Exception;
    protected abstract void salvar(long id, E entrada) throws Exception;
    protected abstract void excluir(long id) throws Exception;
}
