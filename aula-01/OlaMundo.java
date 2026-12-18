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
