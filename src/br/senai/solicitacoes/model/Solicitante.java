package br.senai.solicitacoes.model;

public class Solicitante {
    private int id;
    private String nome;
    private String email;
    private String setor;

    public Solicitante(int id, String nome, String email, String setor) {
        this.id = id;
        setNome(nome);
        setEmail(email);
        setSetor(setor);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome do solicitante é obrigatório.");
        this.nome = nome;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || email.isBlank()) throw new IllegalArgumentException("E-mail do solicitante é obrigatório.");
        this.email = email;
    }

    public String getSetor() { return setor; }
    public void setSetor(String setor) {
        if (setor == null || setor.isBlank()) throw new IllegalArgumentException("Setor do solicitante é obrigatório.");
        this.setor = setor;
    }

    @Override
    public String toString() {
        return nome + " (" + setor + ") - " + email;
    }
}
