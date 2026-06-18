public class produto {
    private int codigo;
    private String nome;
    private String categoria;
    private double preco;
    private int quantidadeEstoque;
    private boolean disponivel;

    public produto (int codigo, String nome, String categoria,
                   double preco, int quantidadeEstoque, boolean disponivel) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.disponivel = disponivel;
    }

    public boolean podeSerVendido() {
        return quantidadeEstoque > 0;
    }

    public boolean podeReceberDesconto() {
        return disponivel && preco > 100;
    }

    public void exibirDados() {
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Categoria: " + categoria);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidadeEstoque);
        System.out.println("Disponível: " + disponivel);

        System.out.println("Pode ser vendido? " +
                (podeSerVendido() ? "Sim" : "Não"));

        System.out.println("Pode receber desconto? " +
                (podeReceberDesconto() ? "Sim" : "Não"));
    }
}