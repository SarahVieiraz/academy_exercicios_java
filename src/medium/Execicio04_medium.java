package medium;

public class Execicio04_medium {
    public static void main(String[] args) {
        int resultado = 1;
        for (int i = 1; i <= 1000; i++) {
            if (resultado>=1000) {
                resultado = 1;
            }
                resultado = resultado * i;
                System.out.println("Valor da interação " + i + " Total das multiplicações: " + resultado);

            }
        System.out.println("Fim das Multiplicações");
        }
    }
