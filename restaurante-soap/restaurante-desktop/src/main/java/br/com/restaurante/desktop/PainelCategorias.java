package br.com.restaurante.desktop;

import br.com.restaurante.contratos.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PainelCategorias extends CadastroPanel<CategoriaDto, PainelCategorias.EntradaCategoria> {
    public record EntradaCategoria(String nome, boolean ativa) {}

    private final JTextField txtNome = new JTextField(25);
    private final JCheckBox chkAtiva = new JCheckBox("Ativa", true);

    public PainelCategorias(Janela janela) {
        super(janela, new String[]{"ID", "Nome", "Ativa"});
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 4, 4, 4);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0; g.gridy = 0; formulario.add(new JLabel("Nome:"), g);
        g.gridx = 1; formulario.add(txtNome, g);
        g.gridx = 2; formulario.add(chkAtiva, g);
    }

    @Override protected long extrairId(CategoriaDto item) { return item.getId(); }
    @Override protected Object[] paraLinha(CategoriaDto item) { return new Object[]{item.getId(), item.getNome(), item.isAtiva() ? "Sim" : "Nao"}; }
    @Override protected void preencherFormulario(CategoriaDto item) { txtNome.setText(item.getNome()); chkAtiva.setSelected(item.isAtiva()); }
    @Override protected void limparFormulario() { txtNome.setText(""); chkAtiva.setSelected(true); }

    @Override
    protected EntradaCategoria lerFormulario() {
        String nome = txtNome.getText().trim();
        if (nome.isEmpty()) throw new IllegalArgumentException("Informe o nome da categoria.");
        return new EntradaCategoria(nome, chkAtiva.isSelected());
    }

    @Override
    protected List<CategoriaDto> listar() throws Exception {
        return janela.conexao.categorias().listarCategorias(new ListarCategoriasRequest()).getCategorias();
    }

    @Override
    protected void salvar(long id, EntradaCategoria entrada) throws Exception {
        if (id <= 0) {
            CriarCategoriaRequest req = new CriarCategoriaRequest();
            req.setNome(entrada.nome());
            req.setAtiva(entrada.ativa());
            janela.conexao.categorias().criarCategoria(req);
        } else {
            AtualizarCategoriaRequest req = new AtualizarCategoriaRequest();
            req.setId(id);
            req.setNome(entrada.nome());
            req.setAtiva(entrada.ativa());
            janela.conexao.categorias().atualizarCategoria(req);
        }
    }

    @Override
    protected void excluir(long id) throws Exception {
        ExcluirCategoriaRequest req = new ExcluirCategoriaRequest();
        req.setId(id);
        janela.conexao.categorias().excluirCategoria(req);
    }
}
