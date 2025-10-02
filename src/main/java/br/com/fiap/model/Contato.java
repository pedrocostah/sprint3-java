package br.com.fiap.model;

public class Contato {
    private String nome, email, telefone, mensagem;
    public Contato(String nome, String email, String telefone, String mensagem) {
        this.nome = nome; this.email = email; this.telefone = telefone; this.mensagem = mensagem;
    }
    public String getNome() { return nome; } public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; } public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getMensagem() { return mensagem; } public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    @Override public String toString() { return "Contato de " + nome + " (" + email + "): " + mensagem; }
}
