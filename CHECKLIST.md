# Checklist de Java pelo mercado — Thiago

Baseado no padrão das vagas Java júnior pesquisadas em 18/12/2026: Java 17+/21, Spring Boot, APIs REST, SQL, Git e testes (JUnit/Mockito).
Marque `[x]` quando conseguir fazer sozinho, sem copiar tutorial. O critério não é "já vi", é "consigo construir e explicar".

## 1. Fundamentos de Java (base de tudo)
- [ ] Instalar JDK (21 ou 25 LTS) e rodar programa pelo terminal e pelo IntelliJ
- [ ] Variáveis e tipos: `int`, `long`, `double`, `boolean`, `char`, `String`
- [ ] Operadores, `if/else`, `switch`, `for`, `while`
- [ ] Métodos, parâmetros e retorno
- [ ] Arrays e manipulação básica de `String`
- [ ] Entrada do teclado com `Scanner`
- **Prova:** calculadora + jogo de adivinhação funcionando

## 2. Orientação a objetos
- [ ] Classes, objetos, construtores e encapsulamento (`private` + getters/setters)
- [ ] Herança, polimorfismo e abstração
- [ ] Interfaces e classes abstratas
- [ ] `equals`, `hashCode` e `toString`
- [ ] Enums e `record`
- [ ] Composição x herança (preferir composição)
- **Prova:** sistema de biblioteca/banco modelado com classes e interfaces

## 3. Java intermediário (muito cobrado em entrevista)
- [ ] Exceções: `try/catch`, `throw`, exceções próprias
- [ ] Collections: `List`, `Set`, `Map` — saber quando usar cada uma
- [ ] `ArrayList` x `LinkedList`, `HashMap` x `TreeMap`
- [ ] Generics
- [ ] Lambdas e Streams (`filter`, `map`, `collect`, `groupingBy`)
- [ ] `Optional` e datas com `java.time`
- **Prova:** gerenciador de tarefas/contatos com busca, filtro e ordenação via Streams

## 4. Git e ferramentas (requisito em praticamente toda vaga)
- [ ] Git: `init`, `add`, `commit`, `push`, `pull`, branches e merge
- [ ] GitHub: repositório organizado, README claro
- [ ] Maven ou Gradle: dependências e build pelo terminal
- [ ] Depuração (debug) no IntelliJ
- **Prova:** projeto publicado no GitHub com commits frequentes e README explicando como rodar

## 5. SQL e banco de dados
- [ ] PostgreSQL ou MySQL instalado e conectado
- [ ] `SELECT`, `INSERT`, `UPDATE`, `DELETE`, `WHERE`, `ORDER BY`
- [ ] Joins (`INNER`, `LEFT`), `GROUP BY`, funções de agregação
- [ ] Chaves primárias/estrangeiras e modelagem simples
- [ ] Índices (o que são e quando ajudam)
- [ ] Transações (conceito de tudo-ou-nada)
- **Prova:** modelar e consultar um banco de pedidos/clientes com joins

## 6. Spring Boot e APIs REST (o coração das vagas)
- [ ] HTTP: métodos, status codes, JSON
- [ ] Spring Boot: criar projeto, estrutura de pastas, `application.properties`
- [ ] Injeção de dependência e beans (entender, não só usar)
- [ ] Controllers REST: `GET`, `POST`, `PUT`, `DELETE`
- [ ] DTOs e validação (`@Valid`, Bean Validation)
- [ ] Tratamento global de erros com respostas padronizadas
- [ ] Paginação, filtros e ordenação
- **Prova:** API REST completa (ex.: loja, clínica ou biblioteca) com validação e erros tratados

## 7. Persistência com JPA/Hibernate
- [ ] Entidades, `@Entity`, relacionamentos (`@OneToMany`, `@ManyToOne`)
- [ ] Spring Data JPA: repositórios e consultas derivadas
- [ ] `@Transactional`
- [ ] Problema N+1 e como evitar
- [ ] Migrações com Flyway (diferencial)
- **Prova:** API do item 6 salvando em PostgreSQL de verdade

## 8. Testes (JUnit/Mockito — separa júnior de candidato)
- [ ] Testes unitários com JUnit 5
- [ ] Mocks com Mockito
- [ ] Testar camada de serviço e controller
- [ ] Testes de integração (básico; Testcontainers é diferencial)
- **Prova:** suíte de testes rodando com `mvn test` sem erro

## 9. Segurança básica
- [ ] Spring Security: autenticação e autorização
- [ ] JWT (conceito e fluxo)
- [ ] Senhas com BCrypt — nunca texto puro
- [ ] Perfis/papéis de usuário (admin x usuário comum)
- **Prova:** API com login e rotas protegidas por perfil

## 10. Produção e diferenciais
- [ ] Docker: rodar sua API + banco com `docker compose`
- [ ] Deploy simples em nuvem
- [ ] Logs e tratamento de erro em produção
- [ ] CI básico com GitHub Actions
- [ ] Noções de microsserviços e mensageria (Kafka/RabbitMQ) — só depois do resto
- **Prova:** API publicada, acessível por URL, com README e testes

## Como usar
1. Siga na ordem — cada bloco usa o anterior.
2. Só marque quando tiver um projeto ou exercício provando.
3. Ao terminar os blocos 1–8 com um projeto forte, você já tem perfil de vaga júnior.
4. Me manda seu progresso que eu atualizo o checklist e aponto o próximo passo.

Fontes da pesquisa de mercado (18/12/2026):
- Serasa Experian — Fullstack Java & Angular Júnior (LinkedIn)
- Ideen — Desenvolvedora Back-End Java Jr (LinkedIn)
- Daniel Advogados — Java Júnior remoto
