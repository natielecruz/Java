import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {

        Evento[] eventos = new Evento[3];

        for (int i = 0; i < 3; i++) {

            JOptionPane.showMessageDialog(null,
                    "Cadastro do Evento " + (i + 1));

            int codigo = Integer.parseInt(
                    JOptionPane.showInputDialog("Digite o código do evento:"));

            String nome = JOptionPane.showInputDialog(
                    "Digite o nome do evento:");

            String local = JOptionPane.showInputDialog(
                    "Digite o local do evento:");

            double valor = Double.parseDouble(
                    JOptionPane.showInputDialog(
                            "Digite o valor da inscrição:"));

            int vagas = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Digite a quantidade de vagas:"));

            int cargaHoraria = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Digite a carga horária (horas):"));

            eventos[i] = new Evento(
                    codigo,
                    nome,
                    local,
                    valor,
                    vagas,
                    cargaHoraria
            );

            if (vagas < 10) {
                JOptionPane.showMessageDialog(
                        null,
                        "ATENÇÃO!\nO evento está com as últimas vagas!",
                        "Alerta",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        }

        System.out.println("===== RELATÓRIO DOS EVENTOS =====");

        for (Evento evento : eventos) {

            evento.exibirInformacoes();

            if (evento.verificarVagas()) {
                System.out.println("Há vagas disponíveis? Sim");
            } else {
                System.out.println("Há vagas disponíveis? Não");
            }

            System.out.println("Situação das vagas: "
                    + evento.situacaoVagas());

            if (evento.possuiDesconto()) {

                System.out.println(
                        "Desconto promocional: SIM");

                System.out.println(
                        "Valor original: R$ "
                                + evento.getValorInscricao());

                System.out.println(
                        "Valor com desconto: R$ "
                                + evento.calcularValorComDesconto());

            } else {

                System.out.println(
                        "Desconto promocional: NÃO");

                System.out.println(
                        "Valor da inscrição: R$ "
                                + evento.getValorInscricao());
            }

            System.out.println("=================================");
        }
    }
}