import java.util.Scanner;

public class InformacoesPessoais {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Digite sua altura em metros (ex: 1,75): ");
        double altura = scanner.nextDouble();

        System.out.println("\n--- Dados Informados ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Altura: " + altura + "m");

        scanner.close();
    }
}