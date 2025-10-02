package br.com.fiap.model;

public class Solucao {
    private String titulo, descricao;
    public Solucao(String titulo, String descricao) { this.titulo = titulo; this.descricao = descricao; }
    public String getTitulo() { return titulo; } public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; } public void setDescricao(String descricao) { this.descricao = descricao; }
    @Override public String toString() { return "** " + titulo + " **\n" + descricao; }
}
