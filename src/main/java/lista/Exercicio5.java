package lista;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        System.out.println("Digite um número de 1 a 7");
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        String[] diasSemana = {
                " ",
                "Segunda-feira",
                "Terça-feira",
                "Quarta-feira",
                "Quinta-feira",
                "Sexta-feira",
                "Sábado",
                "Domingo"
        };

        if(num == 0){
            System.out.println("Dia inválido");
        } else {
            System.out.println("O número escolhido representa o dia: " + diasSemana[num]);
        }

    }
}
