package br.com.fiap.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Checklist {
    private String titulo;
    private List<ChecklistItem> itens = new ArrayList<>();
    public Checklist(String titulo) { this.titulo = titulo; }
    public void adicionarItem(String descricao) { itens.add(new ChecklistItem(descricao)); }
    public boolean marcarConcluido(int indice) {
        if (indice < 0 || indice >= itens.size()) return false;
        itens.get(indice).setConcluido(true); return true;
    }
    public List<ChecklistItem> itensPendentes() { return itens.stream().filter(i -> !i.isConcluido()).collect(Collectors.toList()); }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public List<ChecklistItem> getItens() { return itens; }
    @Override public String toString() {
        StringBuilder sb = new StringBuilder("Checklist: " + titulo + "\n");
        for (int i = 0; i < itens.size(); i++) sb.append(i).append(") ").append(itens.get(i)).append("\n");
        return sb.toString();
    }
}
