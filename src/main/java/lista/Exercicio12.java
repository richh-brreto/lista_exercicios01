package lista;

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite a quantidade de tanques para analisar:");
        int quantidade = scan.nextInt();

        int totalRodado = 0;
        int totalConsumido = 0;

        for(int i = 0; i < quantidade; i ++){
            System.out.println("Digite quantos quilômetros foram rodados: ");
            int autonomia = scan.nextInt();
            System.out.println("Digite a quantidade de gasolina consumida: ");
            int gasolina = scan.nextInt();

            double consumo = (double) autonomia/gasolina;

            totalRodado += autonomia;
            totalConsumido += gasolina;

            System.out.println("Quilômetros rodados nesse tanque: " + autonomia);
            System.out.println("Quantidade de gasolina nesse tanque: " + gasolina);
            System.out.println("Consumo: " + consumo);
        }

        System.out.println("Total de quilômetros percorridos : " + totalRodado);
        System.out.println("Total gasolina consumida: " + totalConsumido);
    }
}

