package medium;
import javax.swing.*;
import java.util.Scanner;

public class Execicio07e08_medium  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] meses = new String[12];

        // Leitura dos meses
        for (int i = 0; i < 12; i++) {
            System.out.print("Digite o nome do mês " + (i + 1) + ": ");
            meses[i] = scanner.nextLine();
        }

        // Exibindo os meses armazenados (opcional, para verificação)
        System.out.println("\nMeses armazenados:");
        for (int i = 0; i < 12; i++) {
            System.out.println((i + 1) + ". " + meses[i]);
        }

        scanner.close();
    }
}
