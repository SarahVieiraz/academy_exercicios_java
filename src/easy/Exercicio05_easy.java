package easy;

import javax.swing.*;

public class Exercicio05_easy {
    public static void main(String[] args) {
        int numero1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro"));
        int numero2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo número inteiro"));
        int numero3 = Integer.parseInt(JOptionPane.showInputDialog("Digite o terceiro número inteiro"));

        int soma = numero1 + numero2 + numero3;
        int subtracao = numero2 - numero1;
        int multiplicacao = numero1 * numero2 * numero3;
        int media = (soma)/3;

        System.out.println("A soma dos 3 números é:" + soma);
        System.out.println("Subtraindo o segundo número do primeiro fica:" + subtracao);
        System.out.println("A multiplicação dos número é:" + multiplicacao);
        System.out.println("O valor da média dos número é:" + media);

    }
}
