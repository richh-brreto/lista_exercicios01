package lista;
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite o primeiro número:");
        int num1 = scan.nextInt();
        System.out.println("Digite o segundo número:");
        int num2 = scan.nextInt();

        if(num1 > num2){
            System.out.printf("O maior número é: %d", num1);
        } else if (num2 > num1){
            System.out.printf("O maior número é: %d", num2);
        } else {
            System.out.println("Os números são iguais");
        }
    }
}
