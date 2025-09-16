package easy;

import javax.swing.*;

public class Exercicio04_easy {
    public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro"));
        int dobro = (2 * numero);

        System.out.println("O dobro do seu número é:" + dobro);

    }
}
