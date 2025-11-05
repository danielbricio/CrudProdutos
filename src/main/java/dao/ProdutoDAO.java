package dao;

import model.Produto;
import util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    // Método para criar a tabela (se não existir)
    public void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS produtos ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "nome TEXT NOT NULL,"
                   + "categoria TEXT,"
                   + "preco REAL,"
                   + "quantidade INTEGER,"
                   + "descricao TEXT"
                   + ");";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.execute();
            System.out.println("Tabela 'produtos' verificada/criada com sucesso.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    // Método para inserir um produto no banco
        public void inserirProduto(Produto produto) {
            String sql = "INSERT INTO produtos (nome, categoria, preco, quantidade, descricao) "
                       + "VALUES (?, ?, ?, ?, ?)";

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                // Substitui os "?" pelos valores do objeto Produto
                stmt.setString(1, produto.getNome());
                stmt.setString(2, produto.getCategoria());
                stmt.setDouble(3, produto.getPreco());
                stmt.setInt(4, produto.getQuantidade());
                stmt.setString(5, produto.getDescricao());

                stmt.executeUpdate();
                System.out.println("Produto inserido com sucesso!");

            } catch (SQLException e) {
                System.out.println("Erro ao inserir produto: " + e.getMessage());
            }
        }
        
        // Método para listar todos os produtos do banco
        public List<Produto> listarProdutos() {
            String sql = "SELECT * FROM produtos";
            List<Produto> produtos = new ArrayList<>();

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    Produto p = new Produto();
                    p.setId(rs.getInt("id"));
                    p.setNome(rs.getString("nome"));
                    p.setCategoria(rs.getString("categoria"));
                    p.setPreco(rs.getDouble("preco"));
                    p.setQuantidade(rs.getInt("quantidade"));
                    p.setDescricao(rs.getString("descricao"));
                    produtos.add(p);
                }

            } catch (SQLException e) {
                System.out.println("Erro ao listar produtos: " + e.getMessage());
            }

            return produtos;
        }

                // Método para atualizar um produto já existente no banco
        public void atualizarProduto(Produto produto) {
            String sql = "UPDATE produtos SET nome = ?, categoria = ?, preco = ?, quantidade = ?, descricao = ? WHERE id = ?";

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                // Preenchendo os parâmetros do UPDATE
                stmt.setString(1, produto.getNome());
                stmt.setString(2, produto.getCategoria());
                stmt.setDouble(3, produto.getPreco());
                stmt.setInt(4, produto.getQuantidade());
                stmt.setString(5, produto.getDescricao());
                stmt.setInt(6, produto.getId());

                // Executa o comando
                int linhasAfetadas = stmt.executeUpdate();

                if (linhasAfetadas > 0) {
                    System.out.println("Produto atualizado com sucesso!");
                } else {
                    System.out.println("Nenhum produto encontrado com o ID informado.");
                }

            } catch (SQLException e) {
                System.out.println("Erro ao atualizar produto: " + e.getMessage());
            }
        }

                // Método para excluir um produto pelo ID
        public void excluirProduto(int id) {
            String sql = "DELETE FROM produtos WHERE id = ?";

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, id); // define o ID que será excluído
                int linhas = stmt.executeUpdate();

                if (linhas > 0) {
                    System.out.println("Produto com ID " + id + " excluído com sucesso!");
                } else {
                    System.out.println("Nenhum produto encontrado com o ID: " + id);
                }
            } catch (SQLException e) {
                System.out.println("Erro ao excluir produto: " + e.getMessage());
            }
        }



 }