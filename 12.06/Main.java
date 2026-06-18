
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        produto[] produtos = new produto[2];

        for (int i = 0; i < 2; i++) {
            System.out.println("\nCadastro do Produto " + (i + 1));

            System.out.print("Código: ");
            int codigo = sc.nextInt();
            sc.nextLine();

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Categoria: ");
            String categoria = sc.nextLine();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();

            System.out.print("Quantidade em estoque: ");
            int quantidade = sc.nextInt();

            System.out.print("Disponível (true/false): ");
            boolean disponivel = sc.nextBoolean();

            produtos[i] = new produto(
                    codigo,
                    nome,
                    categoria,
                    preco,
                    quantidade,
                    disponivel
            );
        }

        System.out.println("\n===== PRODUTOS CADASTRADOS =====");

        for (produto p : produtos) {
            p.exibirDados();
            System.out.println("------------------------");
        }

        sc.close();
    }
}