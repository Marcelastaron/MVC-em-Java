
package view;

import model.Produto;
import java.util.List;

public class ProdutoView {
    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    // Mostra a lista de produtos no console.
     
    public void mostrarListaProdutos(List<Produto> produtos) {
        System.out.println("=== Lista de Produtos ===");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for (Produto p : produtos) {
                System.out.println("ID: " + p.getId() +
                                   " | Nome: " + p.getNome() +
                                   " | Preço: R$" + p.getPreco() +
                                   " | Quantidade: " + p.getQuantidade());
            }
        }
        System.out.println("========================\n");
    }
}
