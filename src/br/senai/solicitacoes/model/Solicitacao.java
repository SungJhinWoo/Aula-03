package br.senai.solicitacoes.model;

/** Representa uma solicitação interna. */
public class Solicitacao {
    private final String titulo;
    private final String descricao;
    private StatusSolicitacao status;

    /** Cria a solicitação e define seu status inicial como ABERTA. */
    public Solicitacao(String titulo, String descricao) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obrigatório.");
        }
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição obrigatória.");
        }
        this.titulo = titulo.trim();
        this.descricao = descricao.trim();
        this.status = StatusSolicitacao.ABERTA;
    }

    /** Atualiza o status para EM_ATENDIMENTO. */
    public void iniciarAtendimento() {
        if (status != StatusSolicitacao.ABERTA) {
            throw new IllegalStateException("Somente solicitações ABERTAS podem iniciar atendimento.");
        }
        status = StatusSolicitacao.EM_ATENDIMENTO;
    }

    /** Atualiza o status para CONCLUIDA. */
    public void concluirAtendimento() {
        if (status != StatusSolicitacao.EM_ATENDIMENTO) {
            throw new IllegalStateException("Somente solicitações EM_ATENDIMENTO podem ser concluídas.");
        }
        status = StatusSolicitacao.CONCLUIDA;
    }

    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public StatusSolicitacao getStatus() { return status; }
}
