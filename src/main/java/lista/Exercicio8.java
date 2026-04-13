package lista;

import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        System.out.println("Digite uma palavra:");
        Scanner scan = new Scanner(System.in);

        String palavra = scan.nextLine();
        String palavraInvertida = "";

        for(int i = palavra.length() - 1; i >= 0; i --){
            palavraInvertida += palavra.charAt(i);
        }

        if(palavraInvertida.equals(palavra)){
            System.out.println("Essa palavra é um palíndromo");
        } else {
            System.out.println("Essa palavra não é um palíndromo");
        }

    }
}
