package br.com.restaurante.desktop;

import javax.swing.*;
import java.awt.*;

public class TelaProdutos extends Janela {
    private final PainelMesas painelMesas;
    private final PainelCategorias painelCategorias;
    private final PainelProdutos painelProdutos;

    public TelaProdutos(ConexaoSoap conexao) {
        super("Restaurante SOA - Administracao", conexao);
        this.painelMesas = new PainelMesas(this);
        this.painelCategorias = new PainelCategorias(this);
        this.painelProdutos = new PainelProdutos(this);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Mesas", painelMesas);
        abas.addTab("Categorias", painelCategorias);
        abas.addTab("Produtos", painelProdutos);

        abas.addChangeListener(e -> {
            int idx = abas.getSelectedIndex();
            if (idx == 0) painelMesas.carregar();
            else if (idx == 1) painelCategorias.carregar();
            else if (idx == 2) painelProdutos.carregarComCategorias();
        });

        add(abas, BorderLayout.CENTER);
        painelMesas.carregar();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ConexaoSoap conexao = solicitarLogin("Login Administrativo (SOAP)", "admin", "admin1234567");
            if (conexao != null) {
                new TelaProdutos(conexao).setVisible(true);
            }
        });
    }
}
