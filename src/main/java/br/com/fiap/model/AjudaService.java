package br.com.fiap.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AjudaService {
    public Checklist montarChecklistConsultaPadrao() {
        Checklist ch = new Checklist("Checklist de Preparação para a Consulta");
        ch.adicionarItem("Verificar conexão com a internet");
        ch.adicionarItem("Garantir bateria do dispositivo acima de 50%");
        ch.adicionarItem("Testar câmera e microfone");
        ch.adicionarItem("Separar documentos e exames médicos");
        ch.adicionarItem("Escolher local silencioso e iluminado");
        return ch;
    }
    public PassoAPasso passoAPassoAcesso() {
        PassoAPasso p = new PassoAPasso("Passo a Passo para Acessar a Consulta");
        p.adicionarPasso(new Passo(1, "Abra o app/portal da consulta."));
        p.adicionarPasso(new Passo(2, "Faça login com seu e-mail/senha."));
        p.adicionarPasso(new Passo(3, "Autorize uso da câmera e microfone."));
        p.adicionarPasso(new Passo(4, "Clique em 'Entrar na consulta'."));
        p.adicionarPasso(new Passo(5, "Aguarde o(a) médico(a) iniciar."));
        return p;
    }
    public List<VideoTutorial> carregarVideosMock() {
        List<VideoTutorial> vids = new ArrayList<>();
        vids.add(new VideoTutorial("Como acessar no iPhone", "https://exemplo/iphone", "iOS"));
        vids.add(new VideoTutorial("Como acessar no Android", "https://exemplo/android", "Android"));
        vids.add(new VideoTutorial("Usando o navegador no computador", "https://exemplo/web", "Web"));
        return vids;
    }
    public List<VideoTutorial> filtrarVideosPorPlataforma(List<VideoTutorial> base, String plataforma) {
        if (plataforma == null || plataforma.isEmpty()) return base;
        String alvo = plataforma.trim().toLowerCase();
        return base.stream().filter(v -> v.getPlataforma() != null && v.getPlataforma().toLowerCase().contains(alvo)).collect(Collectors.toList());
    }
    public ChatChannel contatoImediato() { return new ChatChannel("(11) 4002-8922", "https://t.me/saude_digital_bot"); }
    public List<AppLink> linksLoja() {
        List<AppLink> list = new ArrayList<>();
        list.add(new AppLink("App Store", "https://apps.apple.com/app/consulta-app"));
        list.add(new AppLink("Google Play", "https://play.google.com/store/apps/details?id=consulta.app"));
        return list;
    }
    public List<String> faqBasico() {
        List<String> faq = new ArrayList<>();
        faq.add("Como remarcar? -> Pelo menu Consultas > Remarcar.");
        faq.add("Quais navegadores suportados? -> Chrome, Edge, Safari.");
        faq.add("Preciso de câmera? -> Sim, para teleconsulta com vídeo.");
        return faq;
    }
    public List<Integrante> integrantesMock() {
        List<Integrante> ints = new ArrayList<>();
        ints.add(new Integrante("Pedro Costa", "Product / Dev"));
        ints.add(new Integrante("Colega 1", "Front-end"));
        ints.add(new Integrante("Colega 2", "Back-end"));
        return ints;
    }
    public Solucao solucaoProposta() {
        return new Solucao("Saúde Digital — Portal de Apoio ao Paciente",
                "Site de ajuda com checklist, passo a passo, contato imediato (telefone/Telegram), "
                        + "FAQ, formulário de contato e links para instalar o app nas lojas.");
    }
}
