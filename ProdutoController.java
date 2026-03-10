 
package controller;

import model.Produto;
import view.ProdutoView;

import java.util.ArrayList;
import java.util.List;

public class ProdutoController {
     private final List<Produto> produtos;
    private final ProdutoView view;

    public ProdutoController(ProdutoView view) {
        this.produtos = new ArrayList<>();
        this.view = view;
    }

    public void adicionarProduto(int id, String nome, double preco, int quantidade) {
        if (buscarPorId(id) != null) {
            view.mostrarMensagem("Falha: já existe produto com ID " + id + ".");
            return;
        }
        Produto novoProduto = new Produto(id, nome, preco, quantidade);
        produtos.add(novoProduto);
        view.mostrarMensagem("Produto adicionado: " + nome + ".");
    }

    public void listarProdutos() {
        view.mostrarListaProdutos(produtos);
    }

    public void atualizarQuantidade(int id, int novaQuantidade) {
        Produto p = buscarPorId(id);
        if (p == null) {
            view.mostrarMensagem("Produto com ID " + id + " não encontrado.");
            return;
        }
        p.setQuantidade(novaQuantidade);
        view.mostrarMensagem("Quantidade atualizada para o produto ID " + id + ".");
    }

    public void removerProduto(int id) {
        Produto produtoParaRemover = null;
        for (Produto p : produtos) {
            if (p.getId() == id) {
                produtoParaRemover = p;
                break;
            }
        }
        if (produtoParaRemover != null) {
            produtos.remove(produtoParaRemover);
            view.mostrarMensagem("Produto removido: ID " + id + ".");
        } else {
            view.mostrarMensagem("Produto com ID " + id + " não encontrado.");
        }
    }

    private Produto buscarPorId(int id) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}
