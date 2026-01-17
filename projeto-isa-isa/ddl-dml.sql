DROP TABLE IF EXISTS DesafioDeInsigniaFeita;
DROP TABLE IF EXISTS DesafiosDeInsignia;
DROP TABLE IF EXISTS DesafioDeEspecialidadeFeita;
DROP TABLE IF EXISTS DesafiosDeEspecialidade;
DROP TABLE IF EXISTS Especialidades;
DROP TABLE IF EXISTS AreaDeConhecimento;
DROP TABLE IF EXISTS NoitesAcampadas;
DROP TABLE IF EXISTS DesafiosDeDistintivosFeita;
DROP TABLE IF EXISTS DesafiosDeDistintivos;
DROP TABLE IF EXISTS Vinculo;
DROP TABLE IF EXISTS DadosSaude;
DROP TABLE IF EXISTS Pessoa;
DROP TABLE IF EXISTS Responsavel;
DROP TABLE IF EXISTS ProblemasSaude;
DROP TABLE IF EXISTS Acampamentos;
DROP TABLE IF EXISTS Distintivos;
DROP TABLE IF EXISTS Insignias;
DROP TABLE IF EXISTS TipoSanguineo;

CREATE TABLE TipoSanguineo (
    idTipoSanguineo INT PRIMARY KEY AUTO_INCREMENT,
    tipo VARCHAR(45)
) ENGINE=InnoDB;

CREATE TABLE Insignias (
    idInsignia INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE ProblemasSaude (
    idProblemasSaude INT PRIMARY KEY AUTO_INCREMENT,
    tipoProblema VARCHAR(255),
    descricao VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE Responsavel (
    idResponsavel INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255),
    telefone VARCHAR(255),
    email VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE Distintivos (
    idDistintivos INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(45)
) ENGINE=InnoDB;

CREATE TABLE Acampamentos (
    idAcampamentos INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255),
    data DATETIME
) ENGINE=InnoDB;

CREATE TABLE AreaDeConhecimento (
    idAreaDeConhecimento INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE Pessoa (
    idPessoa INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255),
    dataNascimento DATETIME,
    telefone VARCHAR(45),
    email VARCHAR(255),
    idTipoSanguineo INT,
    FOREIGN KEY (idTipoSanguineo) REFERENCES TipoSanguineo(idTipoSanguineo)
) ENGINE=InnoDB;

CREATE TABLE DadosSaude (
    idPessoa INT,
    idProblemasSaude INT,
    PRIMARY KEY (idPessoa, idProblemasSaude),
    FOREIGN KEY (idPessoa) REFERENCES Pessoa(idPessoa),
    FOREIGN KEY (idProblemasSaude) REFERENCES ProblemasSaude(idProblemasSaude)
) ENGINE=InnoDB;

CREATE TABLE Vinculo (
    idPessoa INT,
    idResponsavel INT,
    PRIMARY KEY (idPessoa, idResponsavel),
    FOREIGN KEY (idPessoa) REFERENCES Pessoa(idPessoa),
    FOREIGN KEY (idResponsavel) REFERENCES Responsavel(idResponsavel)
) ENGINE=InnoDB;

CREATE TABLE DesafiosDeDistintivos (
    idDesafiosDeDistintivos INT PRIMARY KEY AUTO_INCREMENT,
    descricao VARCHAR(100),
    idDistintivos INT,
    FOREIGN KEY (idDistintivos) REFERENCES Distintivos(idDistintivos)
) ENGINE=InnoDB;

CREATE TABLE DesafiosDistintivosFeita (
    idDesafiosDistintivos INT,
    idPessoa INT,
    dataInicio DATETIME,
    dataFim DATETIME,
    PRIMARY KEY (idDesafiosDistintivos, idPessoa),
    FOREIGN KEY (idDesafiosDistintivos) REFERENCES DesafiosDeDistintivos(idDesafiosDeDistintivos),
    FOREIGN KEY (idPessoa) REFERENCES Pessoa(idPessoa)
) ENGINE=InnoDB;

CREATE TABLE NoitesAcampadas (
    idAcampamentos INT,
    idPessoa INT,
    PRIMARY KEY (idAcampamentos, idPessoa),
    FOREIGN KEY (idAcampamentos) REFERENCES Acampamentos(idAcampamentos),
    FOREIGN KEY (idPessoa) REFERENCES Pessoa(idPessoa)
) ENGINE=InnoDB;

CREATE TABLE Especialidades (
    idEspecialidades INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255),
    idAreaDeConhecimento INT,
    FOREIGN KEY (idAreaDeConhecimento) REFERENCES AreaDeConhecimento(idAreaDeConhecimento)
) ENGINE=InnoDB;

CREATE TABLE DesafiosDeEspecialidade (
    idDesafios INT PRIMARY KEY AUTO_INCREMENT,
    descricao VARCHAR(255),
    idEspecialidades INT,
    FOREIGN KEY (idEspecialidades) REFERENCES Especialidades(idEspecialidades)
) ENGINE=InnoDB;

CREATE TABLE DesafioDeEspecialidadeFeita (
    idDesafios INT,
    idPessoa INT,
    data DATETIME,
    PRIMARY KEY (idDesafios, idPessoa),
    FOREIGN KEY (idDesafios) REFERENCES DesafiosDeEspecialidade(idDesafios),
    FOREIGN KEY (idPessoa) REFERENCES Pessoa(idPessoa)
) ENGINE=InnoDB;

CREATE TABLE DesafiosDeInsignia (
    idDesafios INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255),
    idInsignia INT,
    FOREIGN KEY (idInsignia) REFERENCES Insignias(idInsignia)
) ENGINE=InnoDB;

CREATE TABLE DesafioDeInsigniaFeita (
    idDesafios INT,
    idPessoa INT,
    data DATETIME,
    PRIMARY KEY (idDesafios, idPessoa),
    FOREIGN KEY (idDesafios) REFERENCES DesafiosDeInsignia(idDesafios),
    FOREIGN KEY (idPessoa) REFERENCES Pessoa(idPessoa)
) ENGINE=InnoDB;

INSERT INTO TipoSanguineo (tipo) VALUES
('A+'),
('O-'),
('B+'),
('AB-');

INSERT INTO AreaDeConhecimento (nome) VALUES
('Ciência e Tecnologia'),
('Cultura'),
('Desportos'),
('Habilidades Escoteiras'),
('Serviços');

INSERT INTO Insignias (nome) VALUES
('Insígnia do Aprender'),
('Insígnia Campeões da Natureza'),
('Insígnia Reduzir, Reciclar, Reutilizar');

INSERT INTO ProblemasSaude (tipoProblema, descricao) VALUES
('Alergia Alimentar', 'Alergia severa a amendoim, requer EPIPEN.'),
('Asma', 'Asma leve, requer inalador após atividades aeróbicas intensas.'),
('Miopia', 'Dificuldade de visão para longe, usa óculos.');

INSERT INTO Responsavel (nome, telefone, email) VALUES
('Mariana Silva', '(48) 99123-4567', 'mariana.silva@email.com'),
('João Souza', '(48) 99876-5432', 'joao.souza@email.com');

INSERT INTO Distintivos (nome) VALUES
('Lobo Pata Tenra'),
('Lobo Saltador'),
('Lobo Rastreador'),
('Lobo Caçador'),
('Cruzeiro do Sul');

INSERT INTO Acampamentos (nome, data) VALUES
('Acampamento de Outono da Jângal', '2024-05-15 18:00:00'),
('Acantonamento de Inverno', '2024-07-20 09:00:00'),
('Festa Junina na Sede', '2024-06-21 19:00:00');

INSERT INTO Especialidades (nome, idAreaDeConhecimento) VALUES
('Radioamadorismo', 1),
('Animais Peçonhentos', 4),
('Natação', 3),
('Teatro', 2),
('Criptografia', 1);

INSERT INTO DesafiosDeEspecialidade (descricao, idEspecialidades) VALUES
('Conhecer a história do rádio e as bandas de frequência.', 1),
('Identificar 3 tipos de antenas e saber seus usos.', 1),
('Saber usar um rádio comunicador e suas regras básicas.', 1),
('Explicar o código Q e suas aplicações.', 1),
('Montar e testar um circuito elétrico simples.', 1),
('Enviar uma mensagem em Código Morse (5 palavras).', 1),
('Visitar uma estação de rádio ou museu de comunicação.', 1),
('Conhecer as frequências de emergência e como acioná-las.', 1);

INSERT INTO DesafiosDeInsignia (nome, idInsignia) VALUES
('Visitar uma biblioteca ou museu.', 1),
('Ler 5 livros diferentes e resumi-los.', 1),
('Ensinar uma nova habilidade a outro lobinho.', 1),
('Escrever um pequeno conto sobre a Jângal.', 1),
('Aprender o calendário escoteiro e seus termos.', 1),
('Pesquisar sobre uma invenção e apresentá-la à Roca.', 1);

INSERT INTO DesafiosDeDistintivos (descricao, idDistintivos) VALUES
('Conhecer a Promessa e Lei do Lobinho.', 1),
('Saber o Grito da Alcatéia e seu significado.', 1),
('Participar de 3 reuniões da Alcatéia, com uniforme completo.', 1),
('Aprender o significado dos símbolos do ramo lobinho.', 1);

INSERT INTO Pessoa (nome, dataNascimento, telefone, email, idTipoSanguineo) VALUES
('Pedro Lobinho', '2015-11-20 00:00:00', '(48) 99900-1122', 'pedro.lobinho@email.com', 1),
('Lia Escoteira', '2018-08-01 00:00:00', '(48) 99933-4455', 'lia.escoteira@email.com', 2),
('Lucas Explorador', '2016-04-10 00:00:00', '(48) 99966-7788', 'lucas.explorador@email.com', 3);

INSERT INTO DadosSaude (idPessoa, idProblemasSaude) VALUES
(1, 2),
(3, 1),
(3, 3);

INSERT INTO Vinculo (idPessoa, idResponsavel) VALUES
(1, 1),
(2, 2),
(3, 1);

INSERT INTO NoitesAcampadas (idAcampamentos, idPessoa) VALUES
(1, 1),
(2, 1),
(2, 2),
(3, 3);

INSERT INTO DesafiosDistintivosFeita (idDesafiosDistintivos, idPessoa, dataInicio, dataFim) VALUES
(1, 2, '2024-07-01 08:00:00', '2024-07-10 17:00:00'),
(2, 2, '2024-07-05 08:00:00', '2024-07-15 17:00:00'),
(3, 2, '2024-07-01 08:00:00', '2024-07-25 17:00:00'),
(4, 2, '2024-07-10 08:00:00', '2024-07-30 17:00:00');

INSERT INTO DesafioDeEspecialidadeFeita (idDesafios, idPessoa, data) VALUES
(1, 1, '2024-06-01 10:00:00'),
(2, 1, '2024-06-05 15:30:00'),
(3, 1, '2024-06-10 11:00:00'),
(4, 1, '2024-06-15 14:00:00'),
(5, 1, '2024-07-01 10:00:00'),
(6, 1, '2024-07-15 15:30:00'),
(7, 1, '2024-07-20 11:00:00'),
(8, 1, '2024-07-25 14:00:00');

INSERT INTO DesafioDeInsigniaFeita (idDesafios, idPessoa, data) VALUES
(1, 3, '2024-08-10 09:00:00'),
(2, 3, '2024-09-01 10:00:00'),
(3, 3, '2024-09-20 16:00:00');