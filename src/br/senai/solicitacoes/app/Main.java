package br.senai.solicitacoes.app;

import br.senai.solicitacoes.model.Solicitacao;

/** Ponto de entrada do Sistema de Controle de Solicitações. */
public class Main {
    public static void main(String[] args) {
        Solicitacao solicitacao = new Solicitacao(
                "Rede interna",
                "Sem acesso à rede"
        );

        System.out.println("=== SISTEMA DE CONTROLE DE SOLICITAÇÕES ===");
        System.out.println("Título: " + solicitacao.getTitulo());
        System.out.println("Descrição: " + solicitacao.getDescricao());
        System.out.println("Status inicial: " + solicitacao.getStatus());

        solicitacao.iniciarAtendimento();
        System.out.println("Status após iniciar atendimento: " + solicitacao.getStatus());

        solicitacao.concluirAtendimento();
        System.out.println("Status final: " + solicitacao.getStatus());
    }
}
