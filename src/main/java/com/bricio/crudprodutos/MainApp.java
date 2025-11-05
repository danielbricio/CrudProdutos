package com.bricio.crudprodutos;

import dao.ProdutoDAO;
import model.Produto;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoDAO();

        // Garante que a tabela exista
        dao.criarTabela();

        // Excluindo o produto de ID 1 (por exemplo)
        dao.excluirProduto(1);

        // Listando novamente para conferir que foi excluído
        System.out.println("=== Produtos após exclusão ===");
        List<Produto> lista = dao.listarProdutos();
        for (Produto p : lista) {
            System.out.println("ID: " + p.getId());
            System.out.println("Nome: " + p.getNome());
            System.out.println("Categoria: " + p.getCategoria());
            System.out.println("Preço: " + p.getPreco());
            System.out.println("Quantidade: " + p.getQuantidade());
            System.out.println("Descrição: " + p.getDescricao());
            System.out.println("---------------------------");
        }
    }
}
