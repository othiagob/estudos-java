# 00.01 — Como o Java funciona

> **Fase 0 · Tópico 1** — Antes de escrever muito código, você vai entender o que acontece entre o arquivo que você digita e o programa rodando. Esse mapa mental vai te acompanhar por toda a jornada, inclusive quando o Spring entrar em cena.

## Objetivos

Ao concluir este tópico, você será capaz de:

1. Explicar a diferença entre **JDK, JRE e JVM** sem confundir os três;
2. Descrever o caminho **código-fonte → bytecode → execução**;
3. Compilar e rodar um programa Java **pelo terminal**, sem depender da IDE;
4. Ler a estrutura mínima de um programa (`class`, `main`, `System.out.println`) entendendo cada parte;
5. Reconhecer os erros mais comuns de iniciante e saber onde procurar a causa.

## Perguntas iniciais (tente responder antes de ler)

Anote suas respostas no `PROGRESSO.md` ou mentalmente. Errar aqui é esperado — e útil.

1. Se Java é "escreva uma vez, rode em qualquer lugar", o que exatamente é igual em todos os lugares: o código, o arquivo compilado ou o programa que executa?
2. Qual a diferença entre instalar o "Java" para rodar um programa e instalar o "Java" para programar?
3. Quando você aperta o botão ▶ na IDE, o que ela faz por você que você não vê?

---

## 1. O problema que o Java resolveu

Programas escritos em linguagens compiladas tradicionais (como C) são traduzidos para instruções específicas de um sistema operacional e processador. Compilou para Windows, só roda no Windows; mudou a máquina, recompila.

A proposta do Java, desde 1995, é outra: **o programa compilado roda sobre uma máquina virtual**, e cada sistema tem a sua versão dessa máquina. Você entrega o mesmo arquivo compilado para Windows, Linux ou macOS, e quem se adapta é a máquina virtual de cada lugar. É o famoso *"write once, run anywhere"* (escreva uma vez, rode em qualquer lugar).

## 2. As três siglas que você precisa separar

| Sigla | Nome | O que é | Analogia |
|---|---|---|---|
| **JVM** | Java Virtual Machine | O programa que **executa** seu código compilado (bytecode). Existe uma JVM para cada sistema operacional. | O motor que roda a receita |
| **JRE** | Java Runtime Environment | JVM + bibliotecas padrão necessárias para **rodar** programas Java. É o que um usuário final precisaria. | Motor + utensílios básicos |
| **JDK** | Java Development Kit | JRE + ferramentas de **desenvolvimento**: compilador (`javac`), depurador, etc. É o que **você** instala para programar. | A cozinha completa |

Resumo de bolso: **quem programa instala o JDK; quem só usa, precisaria do JRE; quem executa de verdade é a JVM.**

> Nas versões modernas (Java 11+), o JRE deixou de ser distribuído separadamente na prática: você instala o JDK e ele contém tudo. A sigla continua aparecendo em materiais antigos — por isso vale conhecê-la.

### Qual versão instalar?

Use uma versão **LTS** (*Long-Term Support*, suporte de longo prazo): **Java 21 ou Java 25**. A Maratona Java foi gravada com o JDK 15, mas tudo que ela ensina funciona nas versões atuais — e você já fica alinhado com o que o mercado e o Spring modernos pedem.

Confira a instalação no terminal:

```bash
java -version    # mostra a versão da JVM que executa programas
javac -version   # mostra a versão do compilador
```

Se os dois responderem com a mesma versão, seu ambiente está pronto. Se `javac` não for reconhecido, provavelmente você instalou só o ambiente de execução, ou a variável de ambiente `PATH`/`JAVA_HOME` não foi configurada — exatamente o que as aulas 03 e 04 da Maratona resolvem.

## 3. O caminho do código até a execução

```text
  OlaMundo.java          OlaMundo.class             Programa rodando
 ┌──────────────┐  javac  ┌──────────────┐   JVM    ┌──────────────┐
 │ código-fonte │ ──────► │   bytecode   │ ───────► │  execução    │
 │ (você escreve)│ compila │ (portátil)   │ interpreta│ + otimiza    │
 └──────────────┘         └──────────────┘   e compila└──────────────┘
```

1. **Código-fonte (`.java`)** — o texto que você escreve. Legível para humanos, inútil para a máquina.
2. **Compilação (`javac`)** — o compilador lê seu código, verifica erros de sintaxe e de tipos e gera o **bytecode** (`.class`): instruções para a máquina virtual, não para o seu processador. É o bytecode que é portátil.
3. **Execução (JVM)** — a JVM carrega o bytecode, verifica sua segurança e o executa. Durante a execução, um componente chamado **JIT** (*Just-In-Time compiler*) traduz os trechos mais usados para código nativo da sua máquina, para ganhar velocidade. Ou seja: o Java compila **duas vezes** — uma antes (para bytecode) e outra durante (para a sua máquina).
4. **Coleta de lixo (garbage collector)** — enquanto roda, a JVM também cuida da memória: objetos que não são mais usados são removidos automaticamente. Você não libera memória manualmente como em C. (Isso volta com profundidade na Fase 6.)

Erros podem acontecer em dois momentos bem diferentes, e saber distingui-los economiza horas:

- **Erro de compilação:** o `javac` recusa seu código (sintaxe errada, tipo incompatível, variável não declarada). O programa nem começa. A mensagem aponta arquivo e linha.
- **Erro de execução:** compilou, começou a rodar e quebrou no caminho (ex.: dividir por zero, acessar posição inexistente de um array). Aqui nascem as **exceções**, tema da Fase 3.

## 4. Anatomia do primeiro programa

O exemplo deste tópico está em [`exemplos/OlaMundo.java`](exemplos/OlaMundo.java):

```java
public class OlaMundo {
    public static void main(String[] args) {
        System.out.println("Olá, mundo!");
        System.out.println("Meu primeiro programa Java rodando.");
    }
}
```

Linha a linha:

- `public class OlaMundo` — todo código Java vive dentro de uma **classe**. A classe pública precisa ter o **mesmo nome do arquivo** (`OlaMundo.java`). Convenção: nomes de classe começam com letra maiúscula.
- `public static void main(String[] args)` — o **método `main`**, ponto de partida do programa. A JVM procura exatamente essa assinatura para começar. Por enquanto, trate-a como um ritual fixo; cada palavra (`public`, `static`, `void`, `String[] args`) ganhará significado nas Fases 1 e 2.
- `System.out.println(...)` — imprime uma linha no terminal. `System.out` é a saída padrão; `println` imprime e pula de linha (o primo `print` não pula).
- As chaves `{ }` delimitam blocos: o bloco da classe contém o bloco do método, que contém os comandos. Cada comando termina com `;`.

### Compilando e rodando na mão

Dentro da pasta `exemplos/`:

```bash
javac OlaMundo.java   # compila: gera OlaMundo.class
java OlaMundo         # executa: note que é SEM o .class
```

Fazer isso uma vez, manualmente, é importante: a IDE (IntelliJ) faz exatamente esses dois passos quando você aperta ▶ — agora você sabe o que ela esconde. Daqui para frente, use a IDE sem culpa, mas sem mistério.

## 5. Erros comuns neste tópico

| Erro | Causa provável |
|---|---|
| `javac` não é reconhecido | JDK não instalado ou `PATH`/`JAVA_HOME` não configurados |
| `class OlaMundo is public, should be declared in a file named OlaMundo.java` | Nome da classe pública diferente do nome do arquivo (atenção a maiúsculas) |
| `Could not find or load main class` | Rodou com `java OlaMundo.class`, ou está na pasta errada, ou não compilou antes |
| `';' expected` | Faltou ponto e vírgula no fim de um comando |
| Programa compila, mas nada acontece | O código está fora do método `main` |

## Conexão com o DevDojo

Assista, nesta ordem, pausando para prever o que o William vai fazer:

- Aula 01 — O que esperar do curso
- Aula 02 — Como Java funciona
- Aula 03 — Fazendo o download da JDK
- Aula 04 — Configurando variáveis de ambiente
- Aula 05 — Executando compilação manualmente
- Aula 06 — Download da IDE IntelliJ Community
- Aula 07 — Conhecendo a IDE IntelliJ Community
- Aula 08 — Organizando o código em pacotes
- Aula 09 — Comentários e Javadoc

> A Maratona usa JDK 15 e uma versão antiga do IntelliJ. Instale o JDK 21 ou 25 e o IntelliJ atual; os passos são equivalentes.

## Fontes

- Dev.java (Oracle) — trilha oficial de aprendizagem: https://dev.java/learn/
- Documentação da API Java 21: https://docs.oracle.com/en/java/javase/21/docs/api/

## Critério de conclusão

- [ ] Expliquei, com minhas palavras, a diferença entre JDK, JRE e JVM;
- [ ] Compilei e rodei o `OlaMundo` pelo terminal, sem a IDE;
- [ ] Modifiquei o exemplo e previ a saída antes de executar;
- [ ] Resolvi os exercícios de [`exercicios.md`](exercicios.md);
- [ ] Escrevi minha explicação do tópico no `PROGRESSO.md` (Feynman);
- [ ] Agendei as revisões D+1, D+3, D+7, D+14 e D+30.
