package br.com.fiap.model;

public class ChatChannel {
    private String telefone, telegramBot;
    public ChatChannel(String telefone, String telegramBot) { this.telefone = telefone; this.telegramBot = telegramBot; }
    public String getTelefone() { return telefone; } public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getTelegramBot() { return telegramBot; } public void setTelegramBot(String telegramBot) { this.telegramBot = telegramBot; }
    @Override public String toString() { return "Telefone: " + telefone + " | Telegram: " + telegramBot; }
}
