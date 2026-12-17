package br.senai.solicitacoes.model;

import java.time.LocalDateTime;

public class Solicitacao {
    private int id;
    private String titulo;
    private String descricao;
    private LocalDateTime dataAbertura;
    private LocalDateTime dataConclusao;
    private StatusSolicitacao status;
    private Solicitante solicitante;

    public Solicitacao(int id, String titulo, String descricao, Solicitante solicitante) {
        this.id = id;
        setTitulo(titulo);
        setDescricao(descricao);
        setSolicitante(solicitante);
        this.dataAbertura = LocalDateTime.now();
        this.status = StatusSolicitacao.ABERTA;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título é obrigatório.");
        this.titulo = titulo;
    }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descrição é obrigatória.");
        this.descricao = descricao;
    }

    public LocalDateTime getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDateTime dataAbertura) { this.dataAbertura = dataAbertura; }

    public LocalDateTime getDataConclusao() { return dataConclusao; }
    public void setDataConclusao(LocalDateTime dataConclusao) { this.dataConclusao = dataConclusao; }

    public StatusSolicitacao getStatus() { return status; }
    public void setStatus(StatusSolicitacao status) {
        if (status == null) throw new IllegalArgumentException("Status não pode ser nulo.");
        this.status = status;
    }

    public Solicitante getSolicitante() { return solicitante; }
    public void setSolicitante(Solicitante solicitante) {
        if (solicitante == null) throw new IllegalArgumentException("Solicitante é obrigatório.");
        this.solicitante = solicitante;
    }

    public void iniciarAtendimento() {
        if (status != StatusSolicitacao.ABERTA) {
            throw new IllegalStateException("Somente solicitações abertas podem iniciar atendimento.");
        }
        status = StatusSolicitacao.EM_ATENDIMENTO;
    }

    public void concluir() {
        if (status != StatusSolicitacao.EM_ATENDIMENTO) {
            throw new IllegalStateException("Somente solicitações em atendimento podem ser concluídas.");
        }
        status = StatusSolicitacao.CONCLUIDA;
        dataConclusao = LocalDateTime.now();
    }

    public void cancelar() {
        if (status == StatusSolicitacao.CONCLUIDA || status == StatusSolicitacao.CANCELADA) {
            throw new IllegalStateException("Esta solicitação não pode mais ser cancelada.");
        }
        status = StatusSolicitacao.CANCELADA;
    }

    @Override
    public String toString() {
        return "Solicitação #" + id + " | " + titulo + " | " + status
                + " | Solicitante: " + solicitante.getNome();
    }
}
