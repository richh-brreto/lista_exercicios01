package lista;

public class Exercicio7 {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                double divisao = i / 2.0;
                int divisaoInteira = i / 2;
                System.out.println("Divisão com double: " +divisao);
                System.out.println("Divisão com inteiro: " + divisaoInteira);
            }
        }
    }
}
