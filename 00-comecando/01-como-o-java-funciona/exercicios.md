# Exercícios — 00.01 Como o Java funciona

Regra: tente de verdade antes de abrir o gabarito. Travar faz parte do método.

## Nível 1 — Guiados

**1.** Complete as lacunas:

- Quem executa o bytecode é a ______.
- Quem transforma `.java` em `.class` é o ______.
- Para programar, instalo o ______; ele já contém o ambiente de execução.

**2.** Preveja a saída antes de rodar. Depois rode e confira.

```java
public class Teste {
    public static void main(String[] args) {
        System.out.print("Java ");
        System.out.print("é ");
        System.out.println("portátil.");
        System.out.println("Fim.");
    }
}
```

**3.** O arquivo se chama `ola.java` e contém `public class OlaMundo`. O que acontece ao compilar? Por quê?

## Nível 2 — Aplicação

**4.** Crie um programa `Apresentacao.java` que imprima três linhas: seu nome, a cidade onde mora e por que está aprendendo Java. Compile e rode **pelo terminal**.

**5.** Quebre o programa de propósito de três jeitos diferentes (tire um `;`, troque o nome da classe, rode sem compilar). Para cada erro, anote no diário de erros do `PROGRESSO.md`: a mensagem, a causa e como você reconheceria de novo.

**6.** Explique para um amigo imaginário, em no máximo 5 linhas, por que o mesmo arquivo `.class` roda no Windows e no Linux, mas um programa compilado em C normalmente não.

## Nível 3 — Desafio

**7.** Pesquise (na documentação oficial ou com o tutor) e responda: o que é o **JIT** e por que um programa Java pode ficar *mais rápido* depois de rodar por um tempo, enquanto um programa já compilado para código nativo não tem esse comportamento?

**8.** Sem usar a IDE: crie uma pasta nova, escreva um programa que imprima uma "ficha" sua formatada com bordas de caracteres (ex.: `+---+`), compile e execute só pelo terminal. Guarde os comandos que usou — eles são a prova do tópico.

## Revisão espaçada

Use estas perguntas em D+1, D+3, D+7, D+14 e D+30, respondendo **sem olhar** o material:

1. Qual a diferença entre JDK, JRE e JVM?
2. O que é bytecode e por que ele é a peça portátil do Java?
3. Qual comando compila e qual executa? O que cada um recebe como argumento?
4. Erro de compilação vs. erro de execução: dê um exemplo de cada.
5. Por que a classe pública precisa ter o mesmo nome do arquivo?

---

## Gabarito

<details>
<summary>Nível 1 — clique só depois de tentar</summary>

**1.** JVM · `javac` (o compilador do JDK) · JDK.

**2.**
```text
Java é portátil.
Fim.
```
`print` não pula de linha; `println` pula depois de imprimir.

**3.** Erro de compilação: uma classe `public` deve ser declarada em arquivo com o mesmo nome dela — o arquivo deveria se chamar `OlaMundo.java`.

</details>

<details>
<summary>Nível 2 — orientações</summary>

**4.** A classe pública deve se chamar `Apresentacao` e o arquivo `Apresentacao.java`. Comandos: `javac Apresentacao.java` e depois `java Apresentacao`.

**6.** O `.class` contém bytecode, instruções para a máquina virtual — e cada sistema tem sua JVM que traduz esse bytecode para a máquina real. O programa em C já nasce traduzido para um sistema/processador específico.

</details>

<details>
<summary>Nível 3 — orientações</summary>

**7.** O JIT (Just-In-Time) observa o programa rodando e compila os trechos mais executados ("quentes") para código nativo otimizado para aquela máquina e aquele uso. Por isso o desempenho melhora com o tempo de execução. Um binário nativo já vem compilado de forma fixa, sem essa otimização adaptativa em tempo de execução.

**8.** Não há gabarito único: o critério é ter compilado e executado pelo terminal e saber explicar cada comando usado.

</details>
