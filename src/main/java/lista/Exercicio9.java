package lista;

import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite o raio do círculo: ");
        double raio = scan.nextDouble();
        double area = Math.PI * Math.pow(raio, 2);

        System.out.printf("Área do círculo: %f", area);
    }
}
