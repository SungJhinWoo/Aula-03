package br.senai.solicitacoes.app;

import br.senai.solicitacoes.model.Solicitante;
import br.senai.solicitacoes.model.Solicitacao;
import br.senai.solicitacoes.service.ServicoSolicitacao;
import br.senai.solicitacoes.service.ServicoSolicitacaoImpl;

public class Main {
    public static void main(String[] args) {
        ServicoSolicitacao servico = new ServicoSolicitacaoImpl();

        Solicitante solicitante = new Solicitante(
                1, "Micael Josefy", "micael@sistema.com", "TI"
        );

        Solicitacao solicitacao = new Solicitacao(
                1, "Computador sem acesso à rede",
                "O computador do setor está sem conexão com a rede.",
                solicitante
        );

        servico.cadastrar(solicitacao);
        System.out.println("Após cadastro:");
        exibirSolicitacoes(servico);

        servico.atender(1);
        System.out.println("\nApós iniciar atendimento:");
        exibirSolicitacoes(servico);

        servico.concluir(1);
        System.out.println("\nApós concluir:");
        exibirSolicitacoes(servico);
    }

    private static void exibirSolicitacoes(ServicoSolicitacao servico) {
        servico.listar().forEach(System.out::println);
    }
}
