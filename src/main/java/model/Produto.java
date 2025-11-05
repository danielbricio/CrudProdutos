package model;

public class Produto {
    // Atributos privados (encapsulamento)
    private int id;
    private String nome;
    private String categoria;
    private double preco;
    private int quantidade;
    private String descricao;

    // Construtor vazio (necessário para frameworks e para instanciar objetos que serão preenchidos depois)
    public Produto() {
    }

    // Construtor completo (permite criar o objeto já com todos os atributos definidos)
    public Produto(int id, String nome, String categoria, double preco, int quantidade, String descricao) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.quantidade = quantidade;
        this.descricao = descricao;
    }

    // Getters e Setters (métodos públicos para acessar e alterar atributos privados)

    public int getId() { 
        return id; 
    }
    public void setId(int id) { 
        this.id = id; 
    }

    public String getNome() { 
        return nome; 
    }
    public void setNome(String nome) { 
        this.nome = nome; 
    }

    public String getCategoria() { 
        return categoria; 
    }
    public void setCategoria(String categoria) { 
        this.categoria = categoria; 
    }

    public double getPreco() { 
        return preco; 
    }
    public void setPreco(double preco) { 
        this.preco = preco; 
    }

    public int getQuantidade() { 
        return quantidade; 
    }
    public void setQuantidade(int quantidade) { 
        this.quantidade = quantidade; 
    }

    public String getDescricao() { 
        return descricao; 
    }
    public void setDescricao(String descricao) { 
        this.descricao = descricao; 
    }
}