package ControleEstoque;

public class Produto {

    private String nome;
    private int quantidadeEstoque = 0;

    public Produto(String nome, int quantidadeEstoque) {
        this.nome = nome;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getNome() {
        return this.nome;
    }

    public int getQuantidadeEstoque() {
        return this.quantidadeEstoque;
    }

    public void abastercerEstoque(int adicionar) {
        if (adicionar < 0) {
            throw new IllegalArgumentException("Erro: Quantidade de abastecimento inválida.");
        } else {
            this.quantidadeEstoque += adicionar;
        }
    }

    public void vender(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Erro: Quantidade de venda inválida.");
        } else if (quantidade > this.quantidadeEstoque) {
            throw new EstoqueInsuficienteException("Erro: Estoque insuficiente para realizar a baixa.");
        } else {
            this.quantidadeEstoque -= quantidade;
        }
    }
}
