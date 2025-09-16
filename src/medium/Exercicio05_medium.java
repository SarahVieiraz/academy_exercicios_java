package medium;
import javax.swing.*;

public class Exercicio05_medium {
    public static void main(String[] args) {

        int[] numeros;
        numeros = new int[5];

        numeros[0] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        numeros[1] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        numeros[2] = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero inteiro: "));
        numeros[3] = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero inteiro: "));
        numeros[4] = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero inteiro: "));

        int menor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        System.out.println("O menor número digitado foi: " + menor);
    }
}