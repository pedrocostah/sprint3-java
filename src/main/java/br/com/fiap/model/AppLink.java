package br.com.fiap.model;

public class AppLink {
    private String loja, url;
    public AppLink(String loja, String url) { this.loja = loja; this.url = url; }
    public String getLoja() { return loja; } public void setLoja(String loja) { this.loja = loja; }
    public String getUrl() { return url; } public void setUrl(String url) { this.url = url; }
    @Override public String toString() { return loja + " -> " + url; }
}
