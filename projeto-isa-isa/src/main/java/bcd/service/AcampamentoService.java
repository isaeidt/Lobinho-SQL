package bcd.service;

import bcd.model.Acampamento;
import bcd.model.Pessoa;
import bcd.repository.AcampamentoRepository;
import bcd.repository.PessoaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AcampamentoService {

    private final AcampamentoRepository acampamentoRepository;
    private final PessoaRepository pessoaRepository;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public AcampamentoService(AcampamentoRepository acampamentoRepository, PessoaRepository pessoaRepository) {
        this.acampamentoRepository = acampamentoRepository;
        this.pessoaRepository = pessoaRepository;
    }

    @Transactional
    public void cadastrarAcampamento(String nome, String dataString) {
        Acampamento acampamento = new Acampamento();
        acampamento.setNome(nome);

        LocalDate data = LocalDate.parse(dataString, formatter);
        acampamento.setData(data.atStartOfDay());

        acampamentoRepository.save(acampamento);
        System.out.println("Acampamento '" + nome + "' cadastrado com sucesso!");
    }

    public void listarAcampamentos() {
        List<Acampamento> lista = acampamentoRepository.findAll();
        if (lista.isEmpty()) {
            System.out.println("Nenhum acampamento cadastrado.");
        } else {
            System.out.println("\n--- ACAMPAMENTOS / ATIVIDADES ---");
            for (Acampamento a : lista) {
                String dataBonita = a.getData().format(formatter);
                System.out.println("ID: " + a.getId() + " | Nome: " + a.getNome() + " | Data: " + dataBonita);
            }
        }
    }

    @Transactional
    public void registrarParticipacao(Integer idJovem, Integer idAcampamento) {
        Pessoa jovem = pessoaRepository.findById(idJovem)
                .orElseThrow(() -> new RuntimeException("Jovem não encontrado!"));

        Acampamento acampamento = acampamentoRepository.findById(idAcampamento)
                .orElseThrow(() -> new RuntimeException("Acampamento não encontrado!"));

        acampamento.getParticipantes().add(jovem);
        acampamentoRepository.save(acampamento);

        System.out.println("Presença confirmada: " + jovem.getNome() + " no evento " + acampamento.getNome());
    }


}