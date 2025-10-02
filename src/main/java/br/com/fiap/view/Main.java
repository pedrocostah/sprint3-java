package br.com.fiap.view;

import br.com.fiap.model.*;
import br.com.fiap.model.dao.ConsultaDAO;
import br.com.fiap.model.dao.UsuarioDAO;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Usuario usuarioLogado;

    private static void exibirInicial(AjudaService svc) {
        System.out.println("== INICIAL ==");
        System.out.println("Botão: Acesse o vídeo tutorial de como acessar sua consulta");
        System.out.println("-> Abrindo página de Tutoriais...");
        svc.carregarVideosMock().forEach(v -> System.out.println(" - " + v));
        System.out.println("\nLinks para baixar o app:");
        svc.linksLoja().forEach(l -> System.out.println(" * " + l));
        System.out.println();
    }
    private static void exibirAjudaChecklist(AjudaService svc, Scanner in) {
        System.out.println("== AJUDA > CHECKLIST ==");
        Checklist ch = svc.montarChecklistConsultaPadrao();
        System.out.println(ch);
        System.out.print("Marcar item concluído (índice ou -1 para pular): ");
        int idx = -1; try { idx = Integer.parseInt(in.nextLine()); } catch (Exception ignored) {}
        if (idx >= 0) System.out.println(ch.marcarConcluido(idx) ? "Item marcado!" : "Índice inválido.");
        System.out.println("Pendentes:"); ch.itensPendentes().forEach(i -> System.out.println(" - " + i.getDescricao())); System.out.println();
    }
    private static void exibirAjudaPassoAPasso(AjudaService svc) { System.out.println("== AJUDA > PASSO A PASSO ==\n" + svc.passoAPassoAcesso()); }
    private static void exibirAjudaContatoImediato(AjudaService svc) { System.out.println("== AJUDA > Falar com alguém agora ==\n" + svc.contatoImediato()); }
    private static void exibirFAQ(AjudaService svc) { System.out.println("== FAQ =="); svc.faqBasico().forEach(l -> System.out.println(" - " + l)); System.out.println(); }
    private static void exibirContato(Scanner in) {
        System.out.println("== CONTATO ==");
        System.out.print("Nome: "); String nome = in.nextLine();
        System.out.print("E-mail: "); String email = in.nextLine();
        System.out.print("Telefone: "); String fone = in.nextLine();
        System.out.print("Mensagem: "); String msg = in.nextLine();
        String retorno = new ContatoService().enviarMensagem(new Contato(nome, email, fone, msg));
        System.out.println(retorno + "\n");
    }
    private static void exibirIntegrantes(AjudaService svc) { System.out.println("== INTEGRANTES / QUEM SOMOS =="); svc.integrantesMock().forEach(i -> System.out.println(" - " + i)); System.out.println(); }
    private static void exibirSolucao(AjudaService svc) { System.out.println("== SOLUÇÃO ==\n" + svc.solucaoProposta() + "\n"); }
    private static void exibirTutoriaisFiltrados(AjudaService svc, Scanner in) {
        System.out.println("== TUTORIAIS =="); System.out.print("Filtrar por plataforma (iOS/Android/Web ou vazio): ");
        svc.filtrarVideosPorPlataforma(svc.carregarVideosMock(), in.nextLine()).forEach(v -> System.out.println(" - " + v)); System.out.println();
    }

    private static void login(Scanner in) {
        try {
            System.out.println("== LOGIN ==");
            System.out.print("E-mail: "); String email = in.nextLine();
            System.out.print("Senha: ");  String senha = in.nextLine();
            usuarioLogado = new UsuarioDAO().autenticar(email, senha);
            if (usuarioLogado == null) System.out.println("Credenciais inválidas.\n");
            else { System.out.println("Bem-vindo(a), " + usuarioLogado.getNome() + "!\n"); areaPaciente(in); }
        } catch (Exception e) { System.out.println("Erro no login: " + e.getMessage() + "\n"); }
    }
    private static void areaPaciente(Scanner in) {
        boolean loop = true;
        while (loop) {
            System.out.println("== ÁREA DO PACIENTE ==");
            System.out.println("1) Consultas agendadas");
            System.out.println("2) Acessar consulta (simulação)");
            System.out.println("0) Sair"); System.out.print("Escolha: ");
            switch (in.nextLine()) {
                case "1": listarConsultasAgendadas(); break;
                case "2": acessarConsulta(); break;
                case "0": loop = false; break;
                default: System.out.println("Opção inválida.\n");
            }
        }
    }
    private static void listarConsultasAgendadas() {
        if (usuarioLogado == null) { System.out.println("Faça login primeiro.\n"); return; }
        try {
            List<Consulta> consultas = new ConsultaDAO().listarAgendadasPorPaciente(usuarioLogado.getId());
            if (consultas.isEmpty()) System.out.println("Você não possui consultas agendadas.\n");
            else { System.out.println("Suas consultas agendadas:"); consultas.forEach(c -> System.out.println(" - " + c)); System.out.println(); }
        } catch (Exception e) { System.out.println("Erro ao listar consultas: " + e.getMessage() + "\n"); }
    }
    private static void acessarConsulta() {
        if (usuarioLogado == null) { System.out.println("Faça login primeiro.\n"); return; }
        try {
            Consulta proxima = new ConsultaDAO().buscarProximaAgendada(usuarioLogado.getId());
            if (proxima == null) { System.out.println("Nenhuma consulta agendada para acessar.\n"); return; }
            System.out.println("Redirecionando para a sala da consulta...");
            System.out.println("Link: " + (proxima.getLink() == null ? "(sem link cadastrado)" : proxima.getLink()));
            System.out.println("(Simulação concluída)\n");
        } catch (Exception e) { System.out.println("Erro ao acessar consulta: " + e.getMessage() + "\n"); }
    }

    private static void menu() {
        System.out.println("--------- MENU ---------");
        System.out.println("1) Inicial");
        System.out.println("2) Ajuda > Checklist");
        System.out.println("3) Ajuda > Passo a Passo");
        System.out.println("4) Ajuda > Falar com alguém agora");
        System.out.println("5) FAQ");
        System.out.println("6) Contato (formulário)");
        System.out.println("7) Integrantes / Quem Somos");
        System.out.println("8) Solução");
        System.out.println("9) Tutoriais (com filtro)");
        System.out.println("10) Login (área do paciente)");
        System.out.println("0) Sair");
        System.out.print("Escolha: ");
    }

    public static void main(String[] args) {
        AjudaService svc = new AjudaService(); Scanner in = new Scanner(System.in);
        boolean rodando = true;
        while (rodando) {
            menu(); String op = in.nextLine(); System.out.println();
            switch (op) {
                case "1": exibirInicial(svc); break;
                case "2": exibirAjudaChecklist(svc, in); break;
                case "3": exibirAjudaPassoAPasso(svc); break;
                case "4": exibirAjudaContatoImediato(svc); break;
                case "5": exibirFAQ(svc); break;
                case "6": exibirContato(in); break;
                case "7": exibirIntegrantes(svc); break;
                case "8": exibirSolucao(svc); break;
                case "9": exibirTutoriaisFiltrados(svc, in); break;
                case "10": login(in); break;
                case "0": rodando = false; break;
                default: System.out.println("Opção inválida.\n");
            }
        }
        in.close(); System.out.println("Encerrado.");
    }
}
