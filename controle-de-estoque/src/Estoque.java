import java.util.ArrayList;

public class Estoque {

    ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto p) {
        produtos.add(p);
    }

    public void listarProdutos() {
        for (Produto p : produtos) {
            p.mostrarProduto();
        }
    }
}