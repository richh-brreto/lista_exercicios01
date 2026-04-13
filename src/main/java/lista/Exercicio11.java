package lista;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite a primeira palavra: ");
        String palavra1 = scan.nextLine();
        System.out.println("Digite a segunda palavra: ");
        String palavra2 = scan.nextLine();
        String maiorPalavra = "";

        if(palavra1.length() > palavra2.length()){
            maiorPalavra = palavra1;
        } else if (palavra2.length() > palavra1.length()){
            maiorPalavra = palavra2;
        } else {
            maiorPalavra = "Palavras iguais";
        }

        int ordem = palavra1.compareTo(palavra2);

        if(ordem > 0){
            System.out.println("Palavra 1 é a primeira alfabeticamente");
        } else if (ordem < 0){
            System.out.println("Palavra 2 é a primeira alfabeticamente");
        }

        System.out.printf("A maior palavra é %s", maiorPalavra);


    }
}
