package br.senai.solicitacoes.service;

import br.senai.solicitacoes.model.Solicitacao;
import java.util.ArrayList;
import java.util.List;

public class ServicoSolicitacaoImpl implements ServicoSolicitacao {
    private final List<Solicitacao> solicitacoes = new ArrayList<>();

    @Override
    public void cadastrar(Solicitacao solicitacao) {
        if (solicitacao == null) throw new IllegalArgumentException("Solicitação não pode ser nula.");
        solicitacoes.add(solicitacao);
    }

    @Override
    public void atender(int id) {
        localizar(id).iniciarAtendimento();
    }

    @Override
    public void concluir(int id) {
        localizar(id).concluir();
    }

    @Override
    public void cancelar(int id) {
        localizar(id).cancelar();
    }

    @Override
    public List<Solicitacao> listar() {
        return List.copyOf(solicitacoes);
    }

    private Solicitacao localizar(int id) {
        return solicitacoes.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Solicitação " + id + " não encontrada."));
    }
}
