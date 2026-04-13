package lista;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite um texto em uma linha:");
        String texto = scan.nextLine();

        int consoantes = 0, vogais = 0, branco = 0;

        for(int i = 0; i < texto.length(); i ++){
            char c = texto.charAt(i);

            if (!(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')){
                consoantes ++;
            } else if (Character.isSpaceChar(c)){
                branco ++;
            } else {
                vogais ++;
            }
        }

        System.out.printf("Consoantes: %d, Vogais: %d, Brancos: %d", consoantes, vogais, branco);
    }
}
