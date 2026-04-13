package lista;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        System.out.println("Digite uma quantidade de quilômetros");
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        int milhas = num * 1609;

        System.out.printf("A conversão de %d quilômetros para milhas é igual a %d milhas", num, milhas);

    }
}
