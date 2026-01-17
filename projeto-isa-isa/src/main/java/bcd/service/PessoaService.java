package bcd.service;

import bcd.model.*;
import bcd.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;
    private final TipoSanguineoRepository tipoSanguineoRepository;
    private final ResponsavelRepository responsavelRepository;
    private final ProblemasSaudeRepository problemasSaudeRepository;

    private final DesafiosDeDistintivosRepository desafiosDeDistintivosRepository;
    private final DesafiosDistintivosFeitaRepository desafiosDistintivosFeitaRepository;

    private final DesafiosDeEspecialidadeRepository desafiosDeEspecialidadeRepository;
    private final DesafioDeEspecialidadeFeitaRepository desafioDeEspecialidadeFeitaRepository;

    private final InsigniasRepository insigniasRepository;
    private final DesafiosDeInsigniaRepository desafiosDeInsigniaRepository;
    private final DesafioDeInsigniaFeitaRepository desafioDeInsigniaFeitaRepository;

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public PessoaService(PessoaRepository pessoaRepository,
                         TipoSanguineoRepository tipoSanguineoRepository,
                         ResponsavelRepository responsavelRepository,
                         ProblemasSaudeRepository problemasSaudeRepository,
                         DistintivosRepository distintivosRepository,
                         DesafiosDeDistintivosRepository desafiosDeDistintivosRepository,
                         DesafiosDistintivosFeitaRepository desafiosDistintivosFeitaRepository,
                         EspecialidadesRepository especialidadesRepository,
                         DesafiosDeEspecialidadeRepository desafiosDeEspecialidadeRepository,
                         DesafioDeEspecialidadeFeitaRepository desafioDeEspecialidadeFeitaRepository,
                         InsigniasRepository insigniasRepository,
                         DesafiosDeInsigniaRepository desafiosDeInsigniaRepository,
                         DesafioDeInsigniaFeitaRepository desafioDeInsigniaFeitaRepository) {
        this.pessoaRepository = pessoaRepository;
        this.tipoSanguineoRepository = tipoSanguineoRepository;
        this.responsavelRepository = responsavelRepository;
        this.problemasSaudeRepository = problemasSaudeRepository;
        this.desafiosDeDistintivosRepository = desafiosDeDistintivosRepository;
        this.desafiosDistintivosFeitaRepository = desafiosDistintivosFeitaRepository;
        this.desafiosDeEspecialidadeRepository = desafiosDeEspecialidadeRepository;
        this.desafioDeEspecialidadeFeitaRepository = desafioDeEspecialidadeFeitaRepository;
        this.insigniasRepository = insigniasRepository;
        this.desafiosDeInsigniaRepository = desafiosDeInsigniaRepository;
        this.desafioDeInsigniaFeitaRepository = desafioDeInsigniaFeitaRepository;
    }

    @Transactional
    public void registrarNovoLobinho(String nome, String telefone, String email, String dtaNascimento, String tipoSanguineo) {
        TipoSanguineo tipo = tipoSanguineoRepository.findByTipo(tipoSanguineo)
                .orElseThrow(() -> new RuntimeException("Tipo sanguineo nao encontrado"));

        Pessoa novoLobinho = new Pessoa();
        novoLobinho.setNome(nome);
        novoLobinho.setTelefone(telefone);
        if (dtaNascimento != null && !dtaNascimento.isBlank()) {
            LocalDate data = LocalDate.parse(dtaNascimento, formatter);
            novoLobinho.setDataNascimento(data.atStartOfDay());
        }
        novoLobinho.setEmail(email);
        novoLobinho.setTipoSanguineo(tipo);

        pessoaRepository.save(novoLobinho);
        System.out.println("Sucesso! Lobinho salvo com ID: " + novoLobinho.getId());
    }

    @Transactional
    public void adicionarResponsavel(Integer idPessoa, String nomeResp, String telResp, String emailResp) {
        Pessoa pessoa = pessoaRepository.findById(idPessoa).orElseThrow(() -> new RuntimeException("Pessoa nao encontrada"));
        Responsavel responsavel = new Responsavel();
        responsavel.setNome(nomeResp);
        responsavel.setTelefone(telResp);
        responsavel.setEmail(emailResp);
        responsavelRepository.save(responsavel);
        pessoa.getResponsaveis().add(responsavel);
        pessoaRepository.save(pessoa);
        System.out.println("Responsavel vinculado.");
    }

    @Transactional
    public void adicionarProblemaDeSaude(Integer idPessoa, String tipoProblema, String descricao) {
        Pessoa pessoa = pessoaRepository.findById(idPessoa).orElseThrow(() -> new RuntimeException("Pessoa nao encontrada"));
        ProblemasSaude problemasSaude = new ProblemasSaude();
        problemasSaude.setTipoProblema(tipoProblema);
        problemasSaude.setDescricao(descricao);
        problemasSaudeRepository.save(problemasSaude);
        pessoa.getProblemasSaude().add(problemasSaude);
        pessoaRepository.save(pessoa);
        System.out.println("Problema de saude registrado.");
    }

    @Transactional
    public void atualizarPessoa(Integer id, String novoNome, String novoTelefone, String novoEmail, String novaDtaNascimento, String novoTipoSanguineo) {
        Pessoa pessoa = pessoaRepository.findById(id).orElse(null);
        if (pessoa == null) {
            System.out.println("Pessoa nao encontrada.");
            return;
        }
        if (novoNome != null && !novoNome.isBlank()) pessoa.setNome(novoNome);
        if (novoTelefone != null && !novoTelefone.isBlank()) pessoa.setTelefone(novoTelefone);
        if (novoEmail != null && !novoEmail.isBlank()) pessoa.setEmail(novoEmail);
        if (novaDtaNascimento != null && !novaDtaNascimento.isBlank()) {
            LocalDate data = LocalDate.parse(novaDtaNascimento, formatter);
            pessoa.setDataNascimento(data.atStartOfDay());
        }
        if (novoTipoSanguineo != null && !novoTipoSanguineo.isBlank()) {
            TipoSanguineo tipo = tipoSanguineoRepository.findByTipo(novoTipoSanguineo)
                    .orElseThrow(() -> new RuntimeException("Tipo nao encontrado"));
            pessoa.setTipoSanguineo(tipo);
        }
        pessoaRepository.save(pessoa);
        System.out.println("Dados atualizados!");
    }

    @Transactional
    public void consultarDadosCompletos(Integer id) {
        Pessoa lobinho = pessoaRepository.findById(id).orElse(null);
        if (lobinho == null) {
            System.out.println("Jovem nao encontrado.");
            return;
        }

        System.out.println("--- FICHA DO LOBINHO (ID " + id + ") ---");
        System.out.println("Nome: " + lobinho.getNome());
        System.out.println("Telefone: " + lobinho.getTelefone());
        System.out.println("Email: " + lobinho.getEmail());
        if(lobinho.getDataNascimento() != null)
            System.out.println("Data Nasc: " + lobinho.getDataNascimento().format(formatter));
        System.out.println("Tipo Sanguineo: " + lobinho.getTipoSanguineo().getTipo());

        System.out.println("[ SAUDE ]");
        if (lobinho.getProblemasSaude().isEmpty()) System.out.println("- Nenhum registro.");
        else lobinho.getProblemasSaude().forEach(p -> System.out.println("- " + p.getTipoProblema() + ": " + p.getDescricao()));

        System.out.println("[ RESPONSAVEIS ]");
        if (lobinho.getResponsaveis().isEmpty()) System.out.println("- Nenhum vinculado.");
        else lobinho.getResponsaveis().forEach(r -> System.out.println("- " + r.getNome() + " (" + r.getTelefone() + ")"));

        System.out.println("[ ACAMPAMENTOS ]");
        if (lobinho.getAcampamentos().isEmpty()) System.out.println("- Nenhum acampamento.");
        else lobinho.getAcampamentos().forEach(a -> System.out.println("- " + a.getNome() + (a.getData() != null ? " (" + a.getData().format(formatter) + ")" : "")));

        System.out.println("------------------------------------------");
    }

    public void listarPessoas() {
        List<Pessoa> lista = pessoaRepository.findAll();
        if (lista.isEmpty()) System.out.println("Nenhum lobinho cadastrado.");
        else lista.forEach(p -> System.out.println("- " + p.getNome() + " (ID: " + p.getId() + ")"));
    }

    @Transactional
    public void marcarDesafioDistintivo(Integer idPessoa, Integer idDesafio) {
        Pessoa p = pessoaRepository.findById(idPessoa).orElseThrow(() -> new RuntimeException("Pessoa nao encontrada"));
        DesafiosDeDistintivos d = desafiosDeDistintivosRepository.findById(idDesafio).orElseThrow(() -> new RuntimeException("Desafio nao encontrado"));

        DesafiosDistintivosFeita feito = new DesafiosDistintivosFeita();
        feito.setId(new DesafiosDistintivosFeitaId(idDesafio, idPessoa));
        feito.setPessoa(p);
        feito.setDesafio(d);
        feito.setDataInicio(LocalDateTime.now());
        feito.setDataFim(LocalDateTime.now());

        desafiosDistintivosFeitaRepository.save(feito);
        System.out.println("Desafio de Nivel '" + d.getDescricao() + "' marcado como concluido!");
    }

    @Transactional
    public void marcarDesafioEspecialidade(Integer idPessoa, Integer idDesafio) {
        Pessoa p = pessoaRepository.findById(idPessoa).orElseThrow(() -> new RuntimeException("Pessoa nao encontrada"));
        DesafiosDeEspecialidade d = desafiosDeEspecialidadeRepository.findById(idDesafio).orElseThrow(() -> new RuntimeException("Desafio nao encontrado"));

        DesafioDeEspecialidadeFeita feito = new DesafioDeEspecialidadeFeita();
        feito.setId(new DesafioDeEspecialidadeFeitaId(idDesafio, idPessoa));
        feito.setPessoa(p);
        feito.setDesafio(d);
        feito.setData(LocalDateTime.now());

        desafioDeEspecialidadeFeitaRepository.save(feito);
        System.out.println("Requisito de Especialidade '" + d.getDescricao() + "' marcado como concluido!");
    }

    @Transactional
    public void marcarDesafioInsignia(Integer idPessoa, Integer idDesafio) {
        Pessoa p = pessoaRepository.findById(idPessoa).orElseThrow(() -> new RuntimeException("Pessoa nao encontrada"));
        DesafiosDeInsignia d = desafiosDeInsigniaRepository.findById(idDesafio).orElseThrow(() -> new RuntimeException("Desafio nao encontrado"));

        DesafioDeInsigniaFeita feito = new DesafioDeInsigniaFeita();
        feito.setId(new DesafioInsigniaFeitaId(idDesafio, idPessoa));
        feito.setPessoa(p);
        feito.setDesafio(d);
        feito.setData(LocalDateTime.now());

        desafioDeInsigniaFeitaRepository.save(feito);
        System.out.println("Requisito de Insignia '" + d.getNome() + "' marcado como concluido!");
    }

    @Transactional
    public void verificarNivel(Integer idPessoa, String nomeNivel) {
        List<DesafiosDeDistintivos> total = desafiosDeDistintivosRepository.findAllByDistintivos_Nome(nomeNivel);
        if (total.isEmpty()) {
            System.out.println("Nivel '" + nomeNivel + "' nao encontrado ou sem desafios cadastrados.");
            return;
        }

        Long feitos = desafiosDistintivosFeitaRepository.contarDesafiosCompletosPorDistintivo(idPessoa, nomeNivel);

        System.out.println("Progresso " + nomeNivel + ": " + feitos + "/" + total.size());
        if (feitos >= total.size()) {
            System.out.println("PARABENS! O nivel " + nomeNivel + " foi CONQUISTADO!");
        } else {
            System.out.println("Ainda faltam requisitos para avancar.");
        }
    }

    @Transactional
    public void verificarEspecialidade(Integer idPessoa, String nomeEspecialidade) {
        List<DesafiosDeEspecialidade> total = desafiosDeEspecialidadeRepository.findAllByEspecialidade_Nome(nomeEspecialidade);
        if (total.isEmpty()) {
            System.out.println("Especialidade '" + nomeEspecialidade + "' nao encontrada.");
            return;
        }
        Long feitos = desafioDeEspecialidadeFeitaRepository.contarDesafiosFeitosPorEspecialidade(idPessoa, nomeEspecialidade);

        double percentual = (feitos.doubleValue() / total.size()) * 100.0;
        int nivel = 0;
        if (percentual >= 100.0) nivel = 3;
        else if (percentual >= 66.6) nivel = 2;
        else if (percentual >= 33.3) nivel = 1;

        System.out.printf("Especialidade %s: %d/%d (%.0f%%) -> Nivel %d\n", nomeEspecialidade, feitos, total.size(), percentual, nivel);
    }

    @Transactional
    public void verificarCruzeiroDoSul(Integer idPessoa) {
        Pessoa p = pessoaRepository.findById(idPessoa).orElse(null);
        if (p == null) { System.out.println("Jovem nao encontrado."); return; }

        System.out.println("--- ANALISE CRUZEIRO DO SUL: " + p.getNome() + " ---");

        List<DesafiosDeDistintivos> totCacador = desafiosDeDistintivosRepository.findAllByDistintivos_Nome("Lobo Caçador");
        Long feitosCacador = desafiosDistintivosFeitaRepository.contarDesafiosCompletosPorDistintivo(idPessoa, "Lobo Caçador");
        boolean temCacador = !totCacador.isEmpty() && feitosCacador >= totCacador.size();
        System.out.println("1. Lobo Cacador: " + (temCacador ? "OK" : "X (" + feitosCacador + "/" + totCacador.size() + ")"));

        int qtdAcamp = p.getAcampamentos().size();
        System.out.println("2. Acampamentos: " + qtdAcamp + "/3 " + (qtdAcamp >= 3 ? "OK" : "X"));

        List<Especialidades> iniciadas = desafioDeEspecialidadeFeitaRepository.findEspecialidadesConquistadasByPessoa(idPessoa);
        int countNivel3 = 0;
        Set<String> areas = new HashSet<>();

        for (Especialidades esp : iniciadas) {
            List<DesafiosDeEspecialidade> totEsp = desafiosDeEspecialidadeRepository.findAllByEspecialidade_Nome(esp.getNome());
            Long feitosEsp = desafioDeEspecialidadeFeitaRepository.contarDesafiosFeitosPorEspecialidade(idPessoa, esp.getNome());
            if (!totEsp.isEmpty() && feitosEsp >= totEsp.size()) {
                countNivel3++;
                areas.add(esp.getAreaConhecimento().getNome());
            }
        }
        boolean temEspecialidades = countNivel3 >= 5;
        boolean temAreas = areas.size() >= 3;
        System.out.println("3. Especialidades N3: " + countNivel3 + "/5 " + (temEspecialidades ? "OK" : "X"));
        System.out.println("4. Areas Diferentes: " + areas.size() + "/3 " + (temAreas ? "OK" : "X"));

        List<Insignias> todasInsignias = insigniasRepository.findAll();
        boolean temInsignia = false;

        for (Insignias ins : todasInsignias) {
            List<DesafiosDeInsignia> totIns = desafiosDeInsigniaRepository.findAllByInsignia_Id(ins.getId());
            Long feitosIns = desafioDeInsigniaFeitaRepository.contarDesafiosFeitosPorInsignia(idPessoa, ins.getNome());

            if (!totIns.isEmpty() && feitosIns >= totIns.size()) {
                temInsignia = true;
                System.out.println("   -> Conquistou Insignia: " + ins.getNome());
                break;
            }
        }
        System.out.println("5. Insignias Especiais: " + (temInsignia ? "OK" : "X (Nenhuma completa)"));

        if (temCacador && qtdAcamp >= 3 && temEspecialidades && temAreas && temInsignia) {
            System.out.println("RESULTADO: PARABENS! APTO AO CRUZEIRO DO SUL!");
        } else {
            System.out.println("RESULTADO: Faltam requisitos.");
        }
    }

    public void listarDesafiosNivel(String nomeNivel) {
        desafiosDeDistintivosRepository.findAllByDistintivos_Nome(nomeNivel)
                .forEach(d -> System.out.println("ID: " + d.getId() + " - " + d.getDescricao()));
    }

    public void listarDesafiosEspecialidade(String nomeEsp) {
        desafiosDeEspecialidadeRepository.findAllByEspecialidade_Nome(nomeEsp)
                .forEach(d -> System.out.println("ID: " + d.getId() + " - " + d.getDescricao()));
    }

    public void listarInsignias() {
        insigniasRepository.findAll().forEach(i -> System.out.println("ID Insignia: " + i.getId() + " - " + i.getNome()));
    }

    public void listarDesafiosInsignia(Integer idInsignia) {
        desafiosDeInsigniaRepository.findAllByInsignia_Id(idInsignia)
                .forEach(d -> System.out.println("ID Tarefa: " + d.getId() + " - " + d.getNome()));
    }

    public void listarJovensPorEspecialidade(String nomeEspecialidade) {
        List<Pessoa> jovens = desafioDeEspecialidadeFeitaRepository.findJovensByEspecialidade(nomeEspecialidade);

        System.out.println("\n--- JOVENS COM A ESPECIALIDADE: " + nomeEspecialidade + " ---");
        if (jovens.isEmpty()) {
            System.out.println("Nenhum jovem iniciou esta especialidade.");
        } else {
            for (Pessoa p : jovens) {

                System.out.println("- " + p.getNome() + " (ID: " + p.getId() + ")");
            }
        }
    }
    public String nivelLobinho(Integer idPessoa) {
        String[] niveis = {"Lobo Pata Tenra", "Lobo Saltador", "Lobo Rastreador", "Lobo Caçador"};

        for (String nivel : niveis) {
            List<DesafiosDeDistintivos> total = desafiosDeDistintivosRepository.findAllByDistintivos_Nome(nivel);
            Long feitos = desafiosDistintivosFeitaRepository.contarDesafiosCompletosPorDistintivo(idPessoa, nivel);

            if (!total.isEmpty() && feitos < total.size()) {
                return nivel;
            }
        }
        return "Cruzeiro do Sul";
    }

}