package br.com.restaurante.desktop;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

public abstract class Janela extends JFrame {
    protected final ConexaoSoap conexao;
    private boolean ocupado = false;
    private final JLabel statusLabel = new JLabel("Pronto");

    protected Janela(String titulo, ConexaoSoap conexao) {
        super(titulo);
        this.conexao = conexao;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(980, 720);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel barraStatus = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barraStatus.setBorder(BorderFactory.createEtchedBorder());
        barraStatus.add(statusLabel);
        add(barraStatus, BorderLayout.SOUTH);
    }

    public <T> void executarRemoto(String mensagem, Callable<T> acao, Consumer<T> sucesso) {
        if (ocupado) {
            return;
        }
        ocupado = true;
        statusLabel.setText(mensagem);
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws Exception {
                return acao.call();
            }

            @Override
            protected void done() {
                ocupado = false;
                setCursor(Cursor.getDefaultCursor());
                try {
                    T resultado = get();
                    statusLabel.setText("Pronto");
                    sucesso.accept(resultado);
                } catch (Exception ex) {
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;
                    statusLabel.setText("Erro: " + causa.getMessage());
                    JOptionPane.showMessageDialog(
                            Janela.this,
                            causa.getMessage(),
                            "Erro na comunicacao SOAP",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }.execute();
    }

    public static ConexaoSoap solicitarLogin(String titulo, String usuarioPadrao, String senhaPadrao) {
        JTextField urlField = new JTextField("http://localhost:8080/restaurante-servidor");
        JTextField userField = new JTextField(usuarioPadrao);
        JPasswordField passField = new JPasswordField(senhaPadrao);

        JPanel panel = new JPanel(new GridLayout(0, 1, 4, 4));
        panel.add(new JLabel("URL do Servidor:"));
        panel.add(urlField);
        panel.add(new JLabel("Usuario:"));
        panel.add(userField);
        panel.add(new JLabel("Senha:"));
        panel.add(passField);

        int op = JOptionPane.showConfirmDialog(null, panel, titulo, JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (op != JOptionPane.OK_OPTION) {
            return null;
        }
        return new ConexaoSoap(urlField.getText().trim(), userField.getText().trim(), new String(passField.getPassword()));
    }
}
