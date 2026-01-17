package bcd.controller;

import bcd.service.PessoaService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class PessoaController {

    private final PessoaService pessoaService;
    private final Scanner scanner;

    public PessoaController(PessoaService pessoaService, Scanner scanner) {
        this.pessoaService = pessoaService;
        this.scanner = scanner;
    }

    public void cadastrar() {
        System.out.println("\n--- CADASTRAR NOVA PESSOA---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Data de Nascimento (Ex: dd/mm/yyyy): ");
        String dtaNascimento = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Tipo Sanguíneo (Ex: A+, O-, AB+): ");
        String tipoSanguineo = scanner.nextLine();

        pessoaService.registrarNovoLobinho(nome, telefone, email, dtaNascimento, tipoSanguineo);
    }

    public  void consultarDadosCompletos() {
        System.out.println("\n--- CONSULTAR PESSOA ---");
        System.out.print("Id: ");
        String id = scanner.nextLine();
        try {
            pessoaService.consultarDadosCompletos(Integer.parseInt(id));
        } catch (NumberFormatException e) {
            System.out.println("ID Invalido");
        }
    }

    public  void atualizar() {
        System.out.println("\n--- ATUALIZAR PESSOA (Para pular uma opção é só apertar Enter) ---");
        System.out.print("Id: ");
        String id = scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Data de Nascimento (Ex: dd/mm/yyyy): ");
        String dtaNascimento = scanner.nextLine();
        System.out.print("Tipo Sanguíneo (Ex: A+, O-, AB+): ");
        String tipoSanguineo = scanner.nextLine();

        pessoaService.atualizarPessoa(Integer.parseInt(id), nome, telefone, email, dtaNascimento, tipoSanguineo);
    }

    public void adicionarResponsavel() {
        System.out.print("Id do Lobinho: "); String id = scanner.nextLine();
        System.out.print("Nome Resp: "); String nome = scanner.nextLine();
        System.out.print("Telefone: "); String tel = scanner.nextLine();
        System.out.print("Email: "); String email = scanner.nextLine();
        try { pessoaService.adicionarResponsavel(Integer.parseInt(id), nome, tel, email); }
        catch (Exception e) { System.out.println("Erro."); }
    }

    public void adicionarProblemaDeSaude() {
        System.out.print("Id do Lobinho: "); String id = scanner.nextLine();
        System.out.print("Tipo: "); String tipo = scanner.nextLine();
        System.out.print("Descricao: "); String desc = scanner.nextLine();
        try { pessoaService.adicionarProblemaDeSaude(Integer.parseInt(id), tipo, desc); }
        catch (Exception e) { System.out.println("Erro."); }
    }

    public  void listar() {
        System.out.println("\n--- LISTAR PESSOAS---");
        pessoaService.listarPessoas();
    }

    public void marcarTarefa() {
        System.out.println("--- MARCAR TAREFA CUMPRIDA ---");
        System.out.println("1 - Tarefa de Nivel (Pata Tenra...)");
        System.out.println("2 - Tarefa de Especialidade");
        System.out.println("3 - Tarefa de Insignia");
        System.out.print("Opcao: ");
        String op = scanner.nextLine();

        System.out.print("ID do Lobinho: ");
        String idStr = scanner.nextLine();
        if(idStr.isBlank()) return;
        Integer idLobinho = Integer.parseInt(idStr);

        try {
            switch (op) {
                case "1" -> {
                    String nivelAtual = pessoaService.nivelLobinho(idLobinho);
                    System.out.println("Nível atual: " + nivelAtual);
                    pessoaService.listarDesafiosNivel(nivelAtual);
                    System.out.print("Digite o ID da tarefa concluida: ");
                    Integer idTarefa = Integer.parseInt(scanner.nextLine());
                    pessoaService.marcarDesafioDistintivo(idLobinho, idTarefa);
                }
                case "2" -> {
                    System.out.print("Nome da Especialidade (Ex: Culinaria): ");
                    String esp = scanner.nextLine();
                    pessoaService.listarDesafiosEspecialidade(esp);
                    System.out.print("Digite o ID da tarefa concluida: ");
                    Integer idTarefa = Integer.parseInt(scanner.nextLine());
                    pessoaService.marcarDesafioEspecialidade(idLobinho, idTarefa);
                }
                case "3" -> {
                    pessoaService.listarInsignias();
                    System.out.print("Digite o ID da Insignia desejada: ");
                    Integer idIns = Integer.parseInt(scanner.nextLine());
                    pessoaService.listarDesafiosInsignia(idIns);
                    System.out.print("Digite o ID da tarefa concluida: ");
                    Integer idTarefa = Integer.parseInt(scanner.nextLine());
                    pessoaService.marcarDesafioInsignia(idLobinho, idTarefa);
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao marcar tarefa: " + e.getMessage());
        }
    }

    public void verificarProgressao() {
        System.out.println("\n--- VERIFICAR PROGRESSÃO ---");
        System.out.print("Id do Lobinho: ");
        String id = scanner.nextLine();
        String nivelAtual = pessoaService.nivelLobinho(Integer.parseInt(id));
        System.out.println("Nível atual: " + nivelAtual);
        try {
            pessoaService.verificarNivel(Integer.parseInt(id), nivelAtual);
        } catch (Exception e) { System.out.println("Erro."); }
    }

    public void verificarEspecialidade() {
        System.out.println("--- VERIFICAR ESPECIALIDADE ---");
        System.out.print("Id do Lobinho: ");
        String id = scanner.nextLine();
        System.out.print("Nome da Especialidade: ");
        String nome = scanner.nextLine();
        try {
            pessoaService.verificarEspecialidade(Integer.parseInt(id), nome);
        } catch (Exception e) { System.out.println("Erro."); }
    }

    public void verificarCruzeiroDoSul() {
        System.out.println("--- VERIFICAR CRUZEIRO DO SUL ---");
        System.out.print("Id do Lobinho: ");
        String id = scanner.nextLine();
        try {
            pessoaService.verificarCruzeiroDoSul(Integer.parseInt(id));
        } catch (Exception e) { System.out.println("Erro."); }
    }

    public void consultarPorEspecialidade() {
        System.out.println("\n--- BUSCAR JOVENS POR ESPECIALIDADE ---");
        System.out.print("Nome da Especialidade (Ex: Culinaria): ");
        String nome = scanner.nextLine();
        pessoaService.listarJovensPorEspecialidade(nome);
    }

}