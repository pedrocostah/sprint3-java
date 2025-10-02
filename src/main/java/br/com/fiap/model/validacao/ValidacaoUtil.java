package br.com.fiap.model.validacao;

public class ValidacaoUtil {
    public static boolean campoObrigatorio(String v) {
        return v != null && !v.trim().isEmpty();
    }
    public static boolean emailValido(String email) {
        if (!campoObrigatorio(email)) return false;
        return email.matches("^[\\w\\.-]+@[\\w\\.-]+\\.[a-zA-Z]{2,}$");
    }
    public static boolean telefoneValido(String fone) {
        if (!campoObrigatorio(fone)) return false;
        return fone.replaceAll("[^0-9]", "").length() >= 10;
    }
}
