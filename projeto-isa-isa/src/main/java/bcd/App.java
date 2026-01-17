package bcd;

import bcd.controller.PessoaController;
import bcd.controller.AcampamentoController;
import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class App {

    private final Scanner scanner;
    private final PessoaController pessoaController;
    private final AcampamentoController acampamentoController;

    public App(Scanner scanner, PessoaController pessoaController, AcampamentoController acampamentoController) {
        this.scanner = scanner;
        this.pessoaController = pessoaController;
        this.acampamentoController = acampamentoController;
    }

    public void iniciar() {
        System.out.println("--- SISTEMA LOBINHO ---");
        menuPrincipal();
    }

    private void menuPrincipal() {
        while (true) {
            System.out.println("\n1 - Cadastrar Lobinho");
            System.out.println("2 - Consultar Dados Completos do Lobinho");
            System.out.println("3 - Listar todos os Lobinho");
            System.out.println("4 - Atualizar dados de um Lobinho");
            System.out.println("5 - Adicionar Responsável");
            System.out.println("6 - Adicionar Problema de Saúde");
            System.out.println("7 - Marcar tarefa cumprida ");
            System.out.println("8 - Verificar Nivel Atual");
            System.out.println("9 - Verificar Especialidade");
            System.out.println("10 - Verificar Cruzeiro do Sul ");
            System.out.println("11 - Cadastrar Acampamento");
            System.out.println("12 - Registrar Presenca em Acampamento");
            System.out.println("13 - Listar Acampamentos");
            System.out.println("14 - Consultar qual jovem tem uma especialidade");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1" -> pessoaController.cadastrar();
                case "2" -> pessoaController.consultarDadosCompletos();
                case "3" -> pessoaController.listar();
                case "4" -> pessoaController.atualizar();
                case "5" -> pessoaController.adicionarResponsavel();
                case "6" -> pessoaController.adicionarProblemaDeSaude();
                case "7" -> pessoaController.marcarTarefa();
                case "8" -> pessoaController.verificarProgressao();
                case "9" -> pessoaController.verificarEspecialidade();
                case "10" -> pessoaController.verificarCruzeiroDoSul();
                case "11" -> acampamentoController.cadastrar();
                case "12" -> acampamentoController.registrarParticipacao();
                case "13" -> acampamentoController.listar();
                case "14" -> pessoaController.consultarPorEspecialidade();
                case "0" -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }
}