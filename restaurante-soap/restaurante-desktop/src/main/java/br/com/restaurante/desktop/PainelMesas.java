package br.com.restaurante.desktop;

import br.com.restaurante.contratos.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PainelMesas extends CadastroPanel<MesaDto, PainelMesas.EntradaMesa> {
    public record EntradaMesa(int numero, boolean ativa) {}

    private final JTextField txtNumero = new JTextField(10);
    private final JCheckBox chkAtiva = new JCheckBox("Ativa", true);

    public PainelMesas(Janela janela) {
        super(janela, new String[]{"ID", "Numero", "Ativa"});
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 4, 4, 4);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0; g.gridy = 0; formulario.add(new JLabel("Numero da Mesa:"), g);
        g.gridx = 1; formulario.add(txtNumero, g);
        g.gridx = 2; formulario.add(chkAtiva, g);
    }

    @Override protected long extrairId(MesaDto item) { return item.getId(); }
    @Override protected Object[] paraLinha(MesaDto item) { return new Object[]{item.getId(), item.getNumero(), item.isAtiva() ? "Sim" : "Nao"}; }
    @Override protected void preencherFormulario(MesaDto item) { txtNumero.setText(String.valueOf(item.getNumero())); chkAtiva.setSelected(item.isAtiva()); }
    @Override protected void limparFormulario() { txtNumero.setText(""); chkAtiva.setSelected(true); }

    @Override
    protected EntradaMesa lerFormulario() {
        int numero = Integer.parseInt(txtNumero.getText().trim());
        return new EntradaMesa(numero, chkAtiva.isSelected());
    }

    @Override
    protected List<MesaDto> listar() throws Exception {
        return janela.conexao.mesas().listarMesas(new ListarMesasRequest()).getMesas();
    }

    @Override
    protected void salvar(long id, EntradaMesa entrada) throws Exception {
        if (id <= 0) {
            CriarMesaRequest req = new CriarMesaRequest();
            req.setNumero(entrada.numero());
            req.setAtiva(entrada.ativa());
            janela.conexao.mesas().criarMesa(req);
        } else {
            AtualizarMesaRequest req = new AtualizarMesaRequest();
            req.setId(id);
            req.setNumero(entrada.numero());
            req.setAtiva(entrada.ativa());
            janela.conexao.mesas().atualizarMesa(req);
        }
    }

    @Override
    protected void excluir(long id) throws Exception {
        ExcluirMesaRequest req = new ExcluirMesaRequest();
        req.setId(id);
        janela.conexao.mesas().excluirMesa(req);
    }
}
