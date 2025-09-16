package medium;

public class Exercicio03_medium {
    public static void main(String[] args) {
        int anterior = 0;
        int limite = 1500;

        for (int i = 1; i <= limite; i++) {
            int soma = anterior + i;
            System.out.println(anterior + " + " + i + " = " + soma);
            if (soma >= limite) {
                break;
            }
            anterior = soma;

        }
    }
}
