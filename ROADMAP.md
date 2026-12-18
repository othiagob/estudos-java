# Roadmap — Java do básico ao Spring

A jornada completa, em fases. Cada fase termina com um **projeto integrador** e um **critério de avanço**: você só passa para a próxima quando consegue construir e explicar o que aprendeu, sem copiar tutorial.

A ordem segue três referências combinadas: a sequência da **Maratona Java (DevDojo)**, a organização da **documentação oficial do Java** e os pré-requisitos reais do **Spring** — para que, ao chegar no framework, nada pareça mágica.

> Ritmo: não há prazo fixo. Como referência, estudando 1h–1h30 por dia, a maioria das pessoas leva alguns meses até a Fase 5. Constância vence velocidade.

---

## Fase 0 — Começando: como o Java funciona
*Entender a plataforma antes da sintaxe.*

- [ ] **01. Como o Java funciona** — JDK, JRE, JVM, bytecode, compilação, primeiro programa ← *tópico atual*
- [ ] 02. Ambiente de desenvolvimento — IntelliJ, pacotes, compilação manual, depuração básica
- [ ] 03. Anatomia de um programa — classe, método `main`, comentários, convenções de nome

**Projeto:** programa de apresentação que lê dados do teclado e responde.
**Avança quando:** você explica o caminho do código-fonte até a execução e compila/roda um programa sem a IDE.

## Fase 1 — Fundamentos da linguagem
*A sintaxe que você usará todos os dias.*

- [ ] Variáveis e tipos primitivos (tamanhos, limites, casting)
- [ ] `String` — por que não é tipo primitivo, operações básicas
- [ ] Operadores — aritméticos, relacionais, lógicos, atribuição, precedência
- [ ] Condicionais — `if/else`, ternário, `switch` (clássico e moderno)
- [ ] Repetições — `while`, `do-while`, `for`, `break`, `continue`
- [ ] Arrays e arrays multidimensionais, `foreach`
- [ ] Métodos — parâmetros, retorno, sobrecarga, escopo
- [ ] Entrada e saída no console (`Scanner`, formatação)

**Projeto:** calculadora completa + jogo de adivinhação + cadastro simples com arrays.
**Avança quando:** você resolve problemas de lógica só com fundamentos, sem consultar sintaxe básica.

## Fase 2 — Orientação a objetos
*O coração do Java — e a base de tudo no Spring.*

- [ ] Classes, objetos, atributos e métodos; coesão
- [ ] Referências vs. valores; como objetos vivem na memória (introdução)
- [ ] Encapsulamento — `private`, getters/setters, invariantes
- [ ] Construtores e sobrecarga; `this`
- [ ] Associação e composição entre objetos
- [ ] Herança, `super`, sobrescrita, `final`, `static`
- [ ] Polimorfismo, cast e `instanceof`
- [ ] Classes abstratas e interfaces; programar para interfaces
- [ ] Enums
- [ ] `equals`, `hashCode` e `toString` — o contrato entre eles
- [ ] SOLID e boas práticas de modelagem (introdução prática)

**Projeto:** sistema de biblioteca ou banco, modelado com interfaces e polimorfismo, sem framework.
**Avança quando:** você modela um domínio novo em classes com responsabilidades claras e justifica composição vs. herança.

## Fase 3 — APIs essenciais e robustez
*As ferramentas da biblioteca padrão que todo sistema usa.*

- [ ] Exceções — `try/catch/finally`, checked vs. unchecked, exceções próprias, try-with-resources
- [ ] Strings a fundo — imutabilidade, pool, `StringBuilder`, regex
- [ ] Wrappers e autoboxing; `BigDecimal` para dinheiro
- [ ] Datas e horas — `java.time` (`LocalDate`, `Instant`, fusos)
- [ ] Arquivos — `java.nio.file`, leitura/escrita, serialização (conceito)
- [ ] `Optional` e como evitar `NullPointerException`

**Projeto:** gerenciador de tarefas que salva e carrega dados de arquivo, com erros tratados.
**Avança quando:** seu código trata falhas de forma intencional e você sabe explicar cada exceção que lança.

## Fase 4 — Coleções, generics e Java funcional
*Onde a maioria das entrevistas separa quem sabe Java de quem só viu Java.*

- [ ] Coleções — `List`, `Set`, `Map`, `Queue`: quando usar cada uma
- [ ] Complexidade (Big-O) aplicada: por que `HashMap` é rápido, quando `ArrayList` sofre
- [ ] Ordenação — `Comparable` vs. `Comparator`
- [ ] Generics — tipos parametrizados, wildcards, PECS
- [ ] Lambdas e interfaces funcionais; method references
- [ ] Streams — `filter`, `map`, `collect`, `groupingBy`, preguiça (laziness)
- [ ] Classes internas e anônimas (para reconhecer código antigo)

**Projeto:** análise de dados (ex.: vendas/pedidos) com coleções e streams, respondendo perguntas de negócio.
**Avança quando:** você escolhe a coleção certa justificando custo e escreve pipelines de stream legíveis.

## Fase 5 — Java moderno, ferramentas e qualidade
*Trabalhar como um profissional, não só como estudante.*

- [ ] Java moderno — `record`, classes seladas, pattern matching, `var`, text blocks
- [ ] Maven (ou Gradle) — dependências, build, ciclo de vida
- [ ] Testes com JUnit 5 e Mockito; o que testar e o que não testar
- [ ] Git e GitHub no fluxo real — branches, commits claros, pull requests
- [ ] Depuração no IntelliJ e leitura de stack traces
- [ ] Logging e boas práticas de código limpo

**Projeto:** refatorar o projeto da Fase 2/3 com Maven, testes e Java moderno.
**Avança quando:** `mvn test` roda verde e você depura um erro sem chutar.

## Fase 6 — Concorrência e JVM
*O nível avançado que explica o comportamento do sistema em produção.*

- [ ] Threads — ciclo de vida, criação, `Runnable`
- [ ] Sincronização, condições de corrida, `volatile`, locks
- [ ] Executors, pools de threads e `CompletableFuture`
- [ ] Coleções concorrentes e filas bloqueantes
- [ ] Virtual threads (Java 21+)
- [ ] JVM por dentro — heap, stack, garbage collector, JIT (conceitos e diagnóstico básico)
- [ ] Anotações e reflection — a "mágica" que o Spring usa (introdução)

**Projeto:** processador de tarefas em paralelo, medindo ganho e corrigindo uma condição de corrida.
**Avança quando:** você explica por que código concorrente quebra e como o Spring usa reflection/anotações.

## Fase 7 — Dados e integração (ainda sem Spring)
*Entender o que o framework vai automatizar depois.*

- [ ] SQL essencial — consultas, joins, agregações, modelagem simples
- [ ] JDBC — conexão, `PreparedStatement`, transações, pool de conexões (conceito)
- [ ] HTTP na prática — métodos, status, cabeçalhos, JSON
- [ ] Consumir uma API externa com o cliente HTTP do Java
- [ ] Arquitetura em camadas — controller, serviço, repositório (conceito)

**Projeto:** aplicação de console que persiste em PostgreSQL via JDBC e consome uma API pública.
**Avança quando:** você constrói o caminho completo dado → banco → tela sem framework e sente onde ele ajudaria.

## Fase 8 — Ponte para o Spring
*O portão de entrada: só atravessa quem domina as fases anteriores.*

- [ ] Inversão de controle e injeção de dependência (conceito, com exemplo manual)
- [ ] O que o Spring faz por você — e o que ele esconde
- [ ] Revisão geral com projeto integrador e simulado de entrevista

**Critério de prontidão para o Spring:** construir e explicar uma aplicação em camadas, com testes, banco e tratamento de erros, usando só Java. A partir daí, o Spring vira aceleração — não muleta.

## Fase 9 — Spring Boot (próxima jornada)
*Roadmap detalhado será criado ao chegar aqui.*

- Spring Boot e APIs REST; validação e tratamento de erros
- Spring Data JPA e transações
- Spring Security e JWT
- Testes de integração, Docker, deploy e CI

---

## Como este roadmap se conecta ao DevDojo

A Maratona Java cobre, em ordem, fundamentos, orientação a objetos, exceções, classes utilitárias, coleções, generics, lambdas/streams, threads, padrões de projeto e JDBC — ou seja, ela é a espinha dorsal das Fases 0 a 7. Cada tópico desta base indicará as aulas correspondentes da Maratona. Os complementos fora da Maratona são: Java moderno (records, pattern matching, virtual threads), ferramentas/testes em profundidade e a ponte conceitual para o Spring.
