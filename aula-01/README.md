# Aula 1 de Java — pronto para começar amanhã

Thiago, deixei a primeira aula organizada para você não perder tempo decidindo por onde começar. São ~20 minutos, sem instalar um monte de coisa primeiro.

## O objetivo da Aula 1
Entender, na prática, como um programa Java nasce, roda e responde — antes de qualquer teoria longa.

Ao final você vai conseguir:
1. Criar e rodar um `OlaMundo.java`
2. Explicar o que fazem `class`, `main`, `String[] args` e `System.out.println`
3. Ler uma entrada do teclado e imprimir um resultado calculado

## Passo a passo (10 min de setup)

### Opção mais rápida: sem instalar nada
Use um playground online de Java 21/25 no navegador (ex.: Programiz Java Online ou Replit) só para a Aula 1. Ideal para testar hoje sem fricção.

### Opção para continuar estudando: na sua máquina
1. Instale o **JDK 25** (versão LTS atual citada no roadmap) — ou JDK 21 LTS se o seu sistema preferir.
2. Instale o **IntelliJ IDEA Community** (gratuito).
3. Confira no terminal:
   ```bash
   java -version
   javac -version
   ```
   Se os dois responderem com a mesma versão, está pronto.

> Dica: não precisa configurar banco, Spring ou Maven na Aula 1. Isso vem nas etapas 4–6 do roadmap.

## Código da aula — copie, rode, mude

```java
import java.util.Scanner;

public class OlaMundo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Qual é o seu nome? ");
        String nome = teclado.nextLine();

        System.out.print("Quantos anos você tem? ");
        int idade = teclado.nextInt();

        int anoNascimento = 2026 - idade;

        System.out.println("Olá, " + nome + "! Você nasceu por volta de " + anoNascimento + ".");
        System.out.println("Primeiro programa Java rodando. Bem-vindo!");

        teclado.close();
    }
}
```

### O que está acontecendo, linha a linha
- `public class OlaMundo` — todo programa Java vive dentro de uma classe. O nome da classe = nome do arquivo.
- `public static void main(String[] args)` — o ponto de partida. A JVM procura exatamente este método.
- `Scanner teclado = new Scanner(System.in)` — cria um leitor para o que você digita.
- `String nome`, `int idade` — variáveis tipadas: Java exige declarar o tipo.
- `2026 - idade` — uma conta simples para você ver o programa *pensar*, não só imprimir texto fixo.
- `System.out.println(...)` — imprime uma linha no terminal.

## Desafios de 5 minutos (faça um, não os três)
1. **Troque a mensagem:** imprima também quantos anos você terá em 2030.
2. **Some dois números:** leia dois `int` e imprima a soma, a diferença e o produto.
3. **Condição simples:** se a idade for maior ou igual a 18, imprima "Maior de idade"; senão, "Menor de idade". (Isso já prepara a Etapa 1: `if/else`.)

## Checklist de conclusão
- [ ] Rodei o `OlaMundo.java` sem erro
- [ ] Consegui explicar, com minhas palavras, o que o `main` faz
- [ ] Fiz pelo menos um dos três desafios
- [ ] Anotei uma dúvida para a Aula 2

## Próxima aula (quando quiser)
Aula 2 — Variáveis, tipos e operadores: `byte/int/long/double/boolean`, conversão de tipos e as pegadinhas mais comuns de iniciante.

---
*Preparado a partir do roadmap que você pediu hoje: fundamentos (Etapa 1) antes de orientação a objetos, Spring Boot e produção.*
