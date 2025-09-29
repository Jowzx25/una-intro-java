
public class OperacoesMatematicas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro numero inteiro: ");
        int numero1 = scanner.nextInt();

        System.out.print("Digite o segundo numero inteiro: ");
        int numero2 = scanner.nextInt();

        int subtracao = numero1 - numero2;
        int multiplicacao = numero1 * numero2;
        
        System.out.println("A subtracao do primeiro pelo segundo numero e: " + subtracao);
        System.out.println("A multiplicacao do primeiro pelo segundo numero e: " + multiplicacao);

        if (numero2 != 0) {
            double divisao = (double) numero1 / numero2;
            System.out.println("A divisao do primeiro pelo segundo numero e: " + divisao);
        } else {
            System.out.println("Nao e possivel dividir por zero.");
        }

        scanner.close();
    }
}