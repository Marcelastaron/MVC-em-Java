
package main;
import controller.ProdutoController;
import view.ProdutoView;


public class Executar {
 public static void main(String[] args) {
        // Instancia a View
        ProdutoView view = new ProdutoView();

        // Instancia o Controller com a View
        ProdutoController controller = new ProdutoController(view);

        // Executa algumas operações para demonstrar o funcionamento
        controller.adicionarProduto(1, "Monitor", 499.90, 5);
        controller.adicionarProduto(2, "Notebook", 2999.99, 3);

        controller.listarProdutos();

        controller.atualizarQuantidade(1, 10);

        controller.removerProduto(2);

        controller.listarProdutos();
    }
}   

