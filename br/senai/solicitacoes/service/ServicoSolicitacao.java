package br.senai.solicitacoes.service;

import br.senai.solicitacoes.model.Solicitacao;
import java.util.List;

public interface ServicoSolicitacao {
    void cadastrar(Solicitacao solicitacao);
    void atender(int id);
    void concluir(int id);
    void cancelar(int id);
    List<Solicitacao> listar();
}
