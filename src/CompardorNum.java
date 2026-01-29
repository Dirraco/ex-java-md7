import java.util.Scanner;

public class CompardorNum {

    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num1 = scanner.nextInt();

        System.out.println("Digite o segundo número: ");
        int num2 = scanner.nextInt();


        if (num1 > num2) {
            System.out.println("o maior numero é: "+ num1);
        } else if (num1 < num2) {
            System.out.println("o maior numero é: "+ num2);
        }else {
            System.out.println("os dois numeros são iguais");
        }
        scanner.close();
    }
}
