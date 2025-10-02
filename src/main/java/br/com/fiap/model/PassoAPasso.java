package br.com.fiap.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PassoAPasso {
    private String titulo; private List<Passo> passos = new ArrayList<>();
    public PassoAPasso(String titulo) { this.titulo = titulo; }
    public void adicionarPasso(Passo p) { passos.add(p); }
    public List<Passo> listarEmOrdem() { passos.sort(Comparator.comparingInt(Passo::getOrdem)); return passos; }
    @Override public String toString() {
        StringBuilder sb = new StringBuilder(titulo + "\n"); listarEmOrdem().forEach(p -> sb.append(p).append("\n")); return sb.toString();
    }
}
