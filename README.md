# Lobinho

Este projeto implementa um sistema em Java para o gerenciamento de progressão, especialidades e atividades do Lobinho, utilizando persistência de dados com MySQL e JPA/Hibernate. O sistema permite o cadastro de jovens, acompanhamento de tarefas, progressão de níveis e geração de relatórios detalhados.

## Instruções para Compilação e Execução

Para rodar a aplicação, é necessário configurar o banco de dados via Docker e executar o projeto através do IntelliJ IDEA. Siga os passos abaixo:

### 1. Inicialização do Banco de Dados (Docker)

Antes de iniciar a aplicação, é necessário subir o container do MySQL. Execute o seguinte comando no seu terminal:

```bash
docker run -d --rm -p 3306:3306 -e MYSQL_ROOT_PASSWORD=senhaRoot -e MYSQL_DATABASE=bcd -e MYSQL_USER=aluno -e MYSQL_PASSWORD=aluno -e MYSQL_ROOT_HOST='%' --name meumysql mysql/mysql-server:latest
```

**Credenciais configuradas:**

- Banco de Dados: **bcd**
- Usuário: **aluno**
- Senha: **aluno**
- Porta: **3306**

## 2. Configuração no IntelliJ IDEA

1. Abra a aba **Database** no canto direito do IntelliJ.
2. Clique no **+** → *Data Source* → *MySQL*.
3. Preencha com as credenciais acima.
4. Clique em **Test Connection** e depois **OK**.

## 3. Povoando o Banco de Dados

1. Localize o arquivo **ddl-dml.sql** na raiz do projeto.
2. Abra o arquivo no IntelliJ e execute o script.

Isso criará todas as tabelas (DDL) e inserirá os dados iniciais (DML).

## 4. Executando a Aplicação Java

1. Vá até `src/main/java/bcd/LobinhoApplication.java`.
2. Clique com o botão direito e selecione **Run**.
3. O Spring Boot iniciará e exibirá o menu no console.

---

# Exemplos Práticos de Uso

O sistema possui dados iniciais do jovem **Pedro Lobinho (ID 1)**.

## 1. Registro da Progressão de um Jovem

**Exemplo:** marcar que Pedro cumpriu o requisito *Conhecer a Promessa e Lei do Lobinho* do nível *Lobo Pata Tenra*.

Passos:

1. Menu principal → Digite **7**
2. Submenu → Digite **1**
3. ID do Lobinho → **1**
4. Digite o ID da tarefa exibida

**Saída esperada:**

```
Desafio de Nivel 'Conhecer a Promessa e Lei do Lobinho.' marcado como concluido!
```

---

## 2. Geração de Relatórios

### A. Dados Biográficos e Completos
Opção: **2**  
Entrada: **ID 1**

Mostra dados completos como nome, responsáveis e acampamentos.

### B. Jovens com uma Especialidade
Opção: **14**  
Entrada: *Radioamadorismo*

```
--- JOVENS COM A ESPECIALIDADE: Radioamadorismo ---
- Pedro Lobinho (ID: 1)
```

### C. Percentual e Nível da Especialidade
Opção: **9**

```
Especialidade Radioamadorismo: 8/8 (100%) -> Nivel 3
```

### D. Verificar Cruzeiro do Sul
Opção: **10**

```
--- ANALISE CRUZEIRO DO SUL: Pedro Lobinho ---
1. Lobo Cacador: X (0/4)
2. Acampamentos: 2/3 X
3. Especialidades N3: 1/5 X
4. Areas Diferentes: 1/3 X
5. Insignias Especiais: X (Nenhuma completa)
RESULTADO: Faltam requisitos.
```

---

# Referência de Arquivos do Projeto

- **[ddl-dml.sql](/projeto-isa-isa/ddl-dml.sql)** – Script com tabelas e dados.
- **[LobinhoApplication.java](/projeto-isa-isa/src/main/java/bcd/LobinhoApplication.java)** – Classe principal.
- **[application.properties](/projeto-isa-isa/src/main/resources/application.properties)** – Configurações JDBC e Hibernate.
- **[Controller](/projeto-isa-isa/src/main/java/bcd/controller)** – Controle dos dados digitados pelo terminal.
- **[Service](/projeto-isa-isa/src/main/java/bcd/service)** – Lógica da aplicação.
- **[Model](/projeto-isa-isa/src/main/java/bcd/model)** – Modelo das tabelas.
- **[Repository](/projeto-isa-isa/src/main/java/bcd/repository)** – Repositório da tabelas.
