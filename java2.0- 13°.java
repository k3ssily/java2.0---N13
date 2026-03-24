import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine();

        System.out.print("Digite a palavra que você quer procurar: ");
        String palavra = sc.nextLine();

        if (frase.contains(palavra)) {
            System.out.println("A frase tem a palavra.");
        } else {
            System.out.println("A frase nao tem a palavra.");
        }
    }
}