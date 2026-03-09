import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Estoque estoque = new Estoque();

        int opcao;

        do {

            System.out.println("=== CONTROLE DE ESTOQUE ===");
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {

                System.out.print("Nome do produto: ");
                String nome = scanner.nextLine();

                System.out.print("Quantidade: ");
                int quantidade = scanner.nextInt();

                System.out.print("Preço: ");
                double preco = scanner.nextDouble();

                Produto produto = new Produto(nome, quantidade, preco);
                estoque.adicionarProduto(produto);

                System.out.println("Produto adicionado!");

            }

            if (opcao == 2) {

                estoque.listarProdutos();

            }

        } while (opcao != 0);

        scanner.close();
    }
}