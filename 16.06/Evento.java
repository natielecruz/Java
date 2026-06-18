public class Evento {

    private int codigo;
    private String nome;
    private String local;
    private double valorInscricao;
    private int vagasDisponiveis;
    private int cargaHoraria;

    public Evento(int codigo, String nome, String local,
                  double valorInscricao, int vagasDisponiveis,
                  int cargaHoraria) {

        this.codigo = codigo;
        this.nome = nome;
        this.local = local;
        this.valorInscricao = valorInscricao;
        this.vagasDisponiveis = vagasDisponiveis;
        this.cargaHoraria = cargaHoraria;
    }

    public void exibirInformacoes() {
        System.out.println("\n=================================");
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Local: " + local);
        System.out.println("Valor da inscrição: R$ " + valorInscricao);
        System.out.println("Quantidade de vagas: " + vagasDisponiveis);
        System.out.println("Carga horária: " + cargaHoraria + " horas");
    }

    public boolean verificarVagas() {
        return vagasDisponiveis > 0;
    }

    public String situacaoVagas() {

        if (vagasDisponiveis < 10) {
            return "Últimas vagas";
        } else if (vagasDisponiveis >= 10 && vagasDisponiveis <= 30) {
            return "Vagas moderadas";
        } else {
            return "Muitas vagas disponíveis";
        }
    }

    public boolean possuiDesconto() {
        return valorInscricao > 300;
    }

    public double calcularValorComDesconto() {

        if (possuiDesconto()) {
            return valorInscricao * 0.90;
        }

        return valorInscricao;
    }

    public double getValorInscricao() {
        return valorInscricao;
    }

    public int getVagasDisponiveis() {
        return vagasDisponiveis;
    }
}