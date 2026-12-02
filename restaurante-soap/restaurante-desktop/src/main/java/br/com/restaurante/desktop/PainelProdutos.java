package br.com.restaurante.desktop;

import br.com.restaurante.contratos.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PainelProdutos extends CadastroPanel<ProdutoDto, PainelProdutos.EntradaProduto> {
    public record EntradaProduto(long categoriaId, String nome, String descricao, String imagemPath, String preco, String porcao, boolean disponivel) {}

    private record OpcaoCategoria(long id, String nome) {
        @Override public String toString() { return id + " - " + nome; }
    }

    private final JComboBox<OpcaoCategoria> cmbCategoria = new JComboBox<>();
    private final JTextField txtNome = new JTextField(20);
    private final JTextField txtDescricao = new JTextField(25);
    private final JTextField txtImagem = new JTextField(20);
    private final JTextField txtPreco = new JTextField(10);
    private final JTextField txtPorcao = new JTextField(12);
    private final JCheckBox chkDisponivel = new JCheckBox("Disponivel", true);

    public PainelProdutos(Janela janela) {
        super(janela, new String[]{"ID", "Categoria ID", "Nome", "Preco", "Porcao", "Disponivel"});
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 4, 4, 4);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0; g.gridy = 0; formulario.add(new JLabel("Categoria:"), g);
        g.gridx = 1; formulario.add(cmbCategoria, g);
        g.gridx = 2; formulario.add(new JLabel("Nome:"), g);
        g.gridx = 3; formulario.add(txtNome, g);

        g.gridx = 0; g.gridy = 1; formulario.add(new JLabel("Preco (ex 18.50):"), g);
        g.gridx = 1; formulario.add(txtPreco, g);
        g.gridx = 2; formulario.add(new JLabel("Porcao:"), g);
        g.gridx = 3; formulario.add(txtPorcao, g);

        g.gridx = 0; g.gridy = 2; formulario.add(new JLabel("Descricao:"), g);
        g.gridx = 1; formulario.add(txtDescricao, g);
        g.gridx = 2; formulario.add(new JLabel("Imagem Path:"), g);
        g.gridx = 3; formulario.add(txtImagem, g);

        g.gridx = 0; g.gridy = 3; formulario.add(chkDisponivel, g);
    }

    public void carregarComCategorias() {
        janela.executarRemoto("Carregando categorias e produtos...", () -> {
            List<CategoriaDto> cats = janela.conexao.categorias().listarCategorias(new ListarCategoriasRequest()).getCategorias();
            List<ProdutoDto> prods = listar();
            return new Object[]{cats, prods};
        }, res -> {
            @SuppressWarnings("unchecked") List<CategoriaDto> cats = (List<CategoriaDto>) res[0];
            @SuppressWarnings("unchecked") List<ProdutoDto> prods = (List<ProdutoDto>) res[1];
            cmbCategoria.removeAllItems();
            for (CategoriaDto c : cats) {
                cmbCategoria.addItem(new OpcaoCategoria(c.getId(), c.getNome()));
            }
            exibirLista(prods);
        });
    }

    @Override protected long extrairId(ProdutoDto item) { return item.getId(); }
    @Override protected Object[] paraLinha(ProdutoDto item) {
        return new Object[]{item.getId(), item.getCategoriaId(), item.getNome(), item.getPreco(), item.getPorcao(), item.isDisponivel() ? "Sim" : "Nao"};
    }

    @Override
    protected void preencherFormulario(ProdutoDto item) {
        for (int i = 0; i < cmbCategoria.getItemCount(); i++) {
            if (cmbCategoria.getItemAt(i).id() == item.getCategoriaId()) {
                cmbCategoria.setSelectedIndex(i);
                break;
            }
        }
        txtNome.setText(item.getNome());
        txtDescricao.setText(item.getDescricao());
        txtImagem.setText(item.getImagemPath());
        txtPreco.setText(item.getPreco());
        txtPorcao.setText(item.getPorcao());
        chkDisponivel.setSelected(item.isDisponivel());
    }

    @Override
    protected void limparFormulario() {
        txtNome.setText("");
        txtDescricao.setText("");
        txtImagem.setText("");
        txtPreco.setText("");
        txtPorcao.setText("");
        chkDisponivel.setSelected(true);
    }

    @Override
    protected EntradaProduto lerFormulario() {
        OpcaoCategoria cat = (OpcaoCategoria) cmbCategoria.getSelectedItem();
        if (cat == null) throw new IllegalArgumentException("Cadastre/selecione uma categoria primeiro.");
        return new EntradaProduto(
                cat.id(),
                txtNome.getText().trim(),
                txtDescricao.getText().trim(),
                txtImagem.getText().trim(),
                txtPreco.getText().trim().replace(',', '.'),
                txtPorcao.getText().trim(),
                chkDisponivel.isSelected()
        );
    }

    @Override
    protected List<ProdutoDto> listar() throws Exception {
        return janela.conexao.produtos().listarProdutos(new ListarProdutosRequest()).getProdutos();
    }

    @Override
    protected void salvar(long id, EntradaProduto e) throws Exception {
        if (id <= 0) {
            CriarProdutoRequest req = new CriarProdutoRequest();
            req.setCategoriaId(e.categoriaId());
            req.setNome(e.nome());
            req.setDescricao(e.descricao());
            req.setImagemPath(e.imagemPath());
            req.setPreco(e.preco());
            req.setPorcao(e.porcao());
            req.setDisponivel(e.disponivel());
            janela.conexao.produtos().criarProduto(req);
        } else {
            AtualizarProdutoRequest req = new AtualizarProdutoRequest();
            req.setId(id);
            req.setCategoriaId(e.categoriaId());
            req.setNome(e.nome());
            req.setDescricao(e.descricao());
            req.setImagemPath(e.imagemPath());
            req.setPreco(e.preco());
            req.setPorcao(e.porcao());
            req.setDisponivel(e.disponivel());
            janela.conexao.produtos().atualizarProduto(req);
        }
    }

    @Override
    protected void excluir(long id) throws Exception {
        ExcluirProdutoRequest req = new ExcluirProdutoRequest();
        req.setId(id);
        janela.conexao.produtos().excluirProduto(req);
    }
}
