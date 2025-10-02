package br.com.fiap.model;

public class VideoTutorial {
    private String titulo, url, plataforma;
    public VideoTutorial(String titulo, String url, String plataforma) { this.titulo = titulo; this.url = url; this.plataforma = plataforma; }
    public String getTitulo() { return titulo; } public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getUrl() { return url; } public void setUrl(String url) { this.url = url; }
    public String getPlataforma() { return plataforma; } public void setPlataforma(String plataforma) { this.plataforma = plataforma; }
    @Override public String toString() { return String.format("%s (%s) -> %s", titulo, plataforma, url); }
}

