package view;

import javax.swing.*;
import java.awt.*;

import dao.ProdutoDAO;
import model.Produto;

public class MainFrame extends JFrame {

    // Componentes
    private JTextField txtNome, txtPreco, txtQuantidade, txtCodigo;
    private JTextArea txtDescricao;
    private JButton btnInserir, btnListar, btnAtualizar, btnExcluir;

    // Mantemos referência do rótulo do ID para esconder/mostrar junto com o campo
    private JLabel lblId;

    public MainFrame() {
        setTitle("Estoque&Cia - Seu estoque mais organizado!");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 720);                  // Janela 900x720
        setLocationRelativeTo(null);        // Centraliza na tela

        // Fundo azul
        getContentPane().setBackground(new Color(41, 57, 144));
        setLayout(new GridBagLayout());     // Centraliza tudo
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        // ===== Título
        JLabel lblTitulo = new JLabel("Estoque&Cia");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(lblTitulo, gbc);

        // ===== Subtítulo
        JLabel lblSubTitulo = new JLabel("Seu estoque mais organizado!");
        lblSubTitulo.setFont(new Font("SansSerif", Font.ITALIC, 16));
        lblSubTitulo.setForeground(Color.WHITE);
        gbc.gridy = 1;
        add(lblSubTitulo, gbc);

        // ===== Nome
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        add(new JLabel("Nome do Produto:") {{ setForeground(Color.WHITE); }}, gbc);
        txtNome = new JTextField(30);
        gbc.gridx = 1;
        add(txtNome, gbc);

        // ===== Preço
        gbc.gridy = 3;
        gbc.gridx = 0;
        add(new JLabel("Preço:") {{ setForeground(Color.WHITE); }}, gbc);
        txtPreco = new JTextField(10);
        gbc.gridx = 1;
        add(txtPreco, gbc);

        // ===== Quantidade
        gbc.gridy = 4;
        gbc.gridx = 0;
        add(new JLabel("Quantidade:") {{ setForeground(Color.WHITE); }}, gbc);
        txtQuantidade = new JTextField(10);
        gbc.gridx = 1;
        add(txtQuantidade, gbc);

        // ===== ID (gerado) – escondido inicialmente
        gbc.gridy = 5;
        gbc.gridx = 0;
        lblId = new JLabel("ID (gerado):"); lblId.setForeground(Color.WHITE);
        add(lblId, gbc);
        txtCodigo = new JTextField(15);
        txtCodigo.setEditable(false);
        gbc.gridx = 1;
        add(txtCodigo, gbc);

        // ===== Descrição
        gbc.gridy = 6;
        gbc.gridx = 0;
        add(new JLabel("Descrição do Produto:") {{ setForeground(Color.WHITE); }}, gbc);
        txtDescricao = new JTextArea(4, 30);
        JScrollPane scroll = new JScrollPane(txtDescricao);
        gbc.gridx = 1;
        add(scroll, gbc);

        // ===== Botões (rodapé)
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelButtons.setBackground(new Color(41, 57, 144));

        // Inserir
        btnInserir = new JButton("Inserir");
        btnInserir.setBackground(new Color(46, 204, 113));
        btnInserir.setForeground(Color.WHITE);
        btnInserir.addActionListener(e -> {
            try {
                Produto p = new Produto();
                p.setNome(txtNome.getText());
                p.setCategoria("Mercearia"); // simples por enquanto
                p.setPreco(Double.parseDouble(txtPreco.getText()));
                p.setQuantidade(Integer.parseInt(txtQuantidade.getText()));
                p.setDescricao(txtDescricao.getText());

                new ProdutoDAO().inserirProduto(p);
                JOptionPane.showMessageDialog(this, "Produto inserido com sucesso!");

                limparCampos();
                modoEdicao(false); // volta ao modo inclusão
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao inserir: " + ex.getMessage());
            }
        });
        panelButtons.add(btnInserir);

        // Listar (abre a nova janela)
        btnListar = new JButton("Listar");
        btnListar.setBackground(new Color(52, 152, 219));
        btnListar.setForeground(Color.WHITE);
        btnListar.addActionListener(e -> SwingUtilities.invokeLater(() -> new ListarFrame(this)));
        panelButtons.add(btnListar);

        // Atualizar (escondido inicialmente)
        btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBackground(new Color(241, 196, 15));
        btnAtualizar.setForeground(Color.BLACK);
        btnAtualizar.addActionListener(e -> {
            try {
                Produto p = new Produto();
                p.setId(Integer.parseInt(txtCodigo.getText())); // usa o ID numérico
                p.setNome(txtNome.getText());
                p.setCategoria("Mercearia");
                p.setPreco(Double.parseDouble(txtPreco.getText()));
                p.setQuantidade(Integer.parseInt(txtQuantidade.getText()));
                p.setDescricao(txtDescricao.getText());

                new ProdutoDAO().atualizarProduto(p);
                JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");

                limparCampos();
                modoEdicao(false); // volta ao modo inclusão
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + ex.getMessage());
            }
        });
        panelButtons.add(btnAtualizar);

        // (opcional) Excluir no principal — você pode remover se quiser usar só pela lista
        btnExcluir = new JButton("Excluir");
        btnExcluir.setBackground(new Color(231, 76, 60));
        btnExcluir.setForeground(Color.WHITE);
        btnExcluir.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtCodigo.getText());
                new ProdutoDAO().excluirProduto(id);
                JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
                limparCampos();
                modoEdicao(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
            }
        });
        // Se preferir usar só pela ListarFrame, comente a linha abaixo:
        // panelButtons.add(btnExcluir);

        gbc.gridy = 7;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(panelButtons, gbc);

        // Oculta ID e Atualizar por padrão
        modoEdicao(false);

        setVisible(true);
    }

    /* ===================== AUXILIARES ===================== */

    /** Mostra/oculta ID e botão Atualizar. */
    private void modoEdicao(boolean on) {
        lblId.setVisible(on);
        txtCodigo.setVisible(on);
        btnAtualizar.setVisible(on);
        // Se quiser sumir com Excluir do principal:
        btnExcluir.setVisible(false); // ou 'on' se preferir manter
        revalidate();
        repaint();
    }

    /** Preenche a tela com um produto vindo da ListarFrame e ativa modo edição. */
    public void preencherCampos(Produto p) {
        if (p == null) return;
        txtCodigo.setText(String.valueOf(p.getId()));
        txtNome.setText(p.getNome());
        txtPreco.setText(String.valueOf(p.getPreco()));
        txtQuantidade.setText(String.valueOf(p.getQuantidade()));
        txtDescricao.setText(p.getDescricao());
        modoEdicao(true);
    }

    /** Limpa campos de edição. */
    private void limparCampos() {
        txtCodigo.setText("");
        txtNome.setText("");
        txtPreco.setText("");
        txtQuantidade.setText("");
        txtDescricao.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
