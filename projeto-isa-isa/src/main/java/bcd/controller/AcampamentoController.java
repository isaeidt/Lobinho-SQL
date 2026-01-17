package bcd.controller;

import bcd.service.AcampamentoService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AcampamentoController {

    private final AcampamentoService acampamentoService;
    private final Scanner scanner;

    public AcampamentoController(AcampamentoService acampamentoService, Scanner scanner) {
        this.acampamentoService = acampamentoService;
        this.scanner = scanner;
    }

    public void cadastrar() {
        System.out.println("\n--- NOVO ACAMPAMENTO / ATIVIDADE ---");
        System.out.print("Nome do Evento: ");
        String nome = scanner.nextLine();
        System.out.print("Data (dd/mm/yyyy): ");
        String data = scanner.nextLine();

        acampamentoService.cadastrarAcampamento(nome, data);
    }

    public void listar() {
        acampamentoService.listarAcampamentos();
    }

    public void registrarParticipacao() {
        System.out.println("\n--- REGISTRAR PARTICIPAÇÃO ---");
        System.out.print("ID do Jovem: ");
        Integer idJovem = Integer.parseInt(scanner.nextLine());

        acampamentoService.listarAcampamentos();
        System.out.print("ID do Acampamento: ");
        Integer idAcamp = Integer.parseInt(scanner.nextLine());

        acampamentoService.registrarParticipacao(idJovem, idAcamp);
    }
}