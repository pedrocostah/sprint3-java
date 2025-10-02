package br.com.fiap.model;

import br.com.fiap.model.validacao.ValidacaoUtil;

public class ContatoService {
    public boolean validar(Contato c) {
        return ValidacaoUtil.campoObrigatorio(c.getNome())
                && ValidacaoUtil.emailValido(c.getEmail())
                && ValidacaoUtil.telefoneValido(c.getTelefone())
                && ValidacaoUtil.campoObrigatorio(c.getMensagem());
    }
    public String enviarMensagem(Contato c) {
        if (!validar(c)) return "Falha ao enviar: dados inválidos.";
        return "Mensagem enviada com sucesso! Em breve entraremos em contato.";
    }
}
