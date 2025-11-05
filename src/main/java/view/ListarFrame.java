package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.ProdutoDAO;
import model.Produto;

/**
 * Janela de listagem de produtos com ações Editar / Excluir / Recarregar / Fechar.
 * - Editar: envia o produto selecionado para o MainFrame (preenche campos e habilita Atualizar).
 * - Excluir: remove do banco pelo ID.
 * - Recarregar: atualiza a tabela a partir do banco.
 * - Fechar: fecha a janela (com cor padronizada).
 */
public class ListarFrame extends JFrame {

    private final MainFrame parentMain;         // referência para devolver o item no "Editar"
    private JTable tabela;
    private DefaultTableModel modelo;

    public ListarFrame(MainFrame parentMain) {
        this.parentMain = parentMain;

        setTitle("Lista de Produtos - Estoque&Cia");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 450);
        setLocationRelativeTo(null);

        // fundo da janela (azul do app)
        getContentPane().setBackground(new Color(41, 57, 144));
        setLayout(new BorderLayout(10, 10));

        // ====== TABELA ======
        modelo = new DefaultTableModel(
                new Object[]{"ID", "Nome", "Categoria", "Preço", "Quantidade", "Descrição"}, 0
        ) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
            @Override public Class<?> getColumnClass(int columnIndex) {
                return switch (columnIndex) {
                    case 0, 4 -> Integer.class; // ID, Quantidade
                    case 3 -> Double.class;     // Preço
                    default -> String.class;
                };
            }
        };
        tabela = new JTable(modelo);
        tabela.setRowHeight(22);
        tabela.setFillsViewportHeight(true);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setReorderingAllowed(false);

        // Larguras sugeridas
        int[] widths = {60, 180, 120, 80, 100, 320};
        for (int i = 0; i < widths.length; i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        add(scroll, BorderLayout.CENTER);

        // ====== BARRA DE AÇÕES ======
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 12));
        actions.setBackground(new Color(41, 57, 144));

        JButton btnEditar = new JButton("Editar");
        btnEditar.setBackground(new Color(241, 196, 15));
        btnEditar.setForeground(Color.BLACK);

        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setBackground(new Color(231, 76, 60));
        btnExcluir.setForeground(Color.WHITE);

        JButton btnRecarregar = new JButton("Recarregar");
        btnRecarregar.setBackground(new Color(52, 152, 219));
        btnRecarregar.setForeground(Color.WHITE);

        JButton btnFechar = new JButton("Fechar");
        // padronizado no mesmo tom do azul (como solicitado)
        btnFechar.setBackground(new Color(52, 152, 219));
        btnFechar.setForeground(Color.WHITE);

        actions.add(btnEditar);
        actions.add(btnExcluir);
        actions.add(btnRecarregar);
        actions.add(btnFechar);

        add(actions, BorderLayout.SOUTH);

        // ====== AÇÕES ======

        // Carregar ao abrir
        carregarProdutos();

        // Editar -> devolve para o MainFrame e fecha
        btnEditar.addActionListener(e -> {
            Produto selecionado = obterProdutoSelecionado();
            if (selecionado == null) return;

            if (parentMain != null) {
                parentMain.preencherCampos(selecionado);
            }
            dispose(); // fecha a listagem
        });

        // Excluir do banco
        btnExcluir.addActionListener(e -> {
            Produto selecionado = obterProdutoSelecionado();
            if (selecionado == null) return;

            int op = JOptionPane.showConfirmDialog(
                    this,
                    "Excluir o produto ID " + selecionado.getId() + " - \"" + selecionado.getNome() + "\"?",
                    "Confirmar exclusão",
                    JOptionPane.YES_NO_OPTION
            );
            if (op != JOptionPane.YES_OPTION) return;

            try {
                new ProdutoDAO().excluirProduto(selecionado.getId());
                carregarProdutos();
                JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
            }
        });

        // Recarregar tabela
        btnRecarregar.addActionListener(e -> carregarProdutos());

        // Fechar janela
        btnFechar.addActionListener(e -> dispose());

        setVisible(true);
    }

    /** Recarrega a tabela a partir do banco (limpa e preenche). */
    private void carregarProdutos() {
        try {
            // Limpa linhas
            modelo.setRowCount(0);

            List<Produto> lista = new ProdutoDAO().listarProdutos();
            for (Produto p : lista) {
                modelo.addRow(new Object[]{
                        p.getId(),
                        p.getNome(),
                        p.getCategoria(),
                        p.getPreco(),
                        p.getQuantidade(),
                        p.getDescricao()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar produtos: " + e.getMessage());
        }
    }

    /** Obtém o produto selecionado na tabela (ou exibe alerta). */
    private Produto obterProdutoSelecionado() {
        int row = tabela.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.");
            return null;
        }

        // Converte para índice do modelo, caso haja sorter no futuro
        int modelRow = tabela.convertRowIndexToModel(row);

        Produto p = new Produto();
        p.setId((Integer) modelo.getValueAt(modelRow, 0));
        p.setNome(String.valueOf(modelo.getValueAt(modelRow, 1)));
        p.setCategoria(String.valueOf(modelo.getValueAt(modelRow, 2)));

        Object precoObj = modelo.getValueAt(modelRow, 3);
        p.setPreco(precoObj instanceof Double
                ? (Double) precoObj
                : Double.parseDouble(String.valueOf(precoObj)));

        Object qtdObj = modelo.getValueAt(modelRow, 4);
        p.setQuantidade(qtdObj instanceof Integer
                ? (Integer) qtdObj
                : Integer.parseInt(String.valueOf(qtdObj)));

        p.setDescricao(String.valueOf(modelo.getValueAt(modelRow, 5)));
        return p;
    }
}
