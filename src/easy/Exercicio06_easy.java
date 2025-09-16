package easy;

import javax.swing.*;

public class Exercicio06_easy {
    public static void main(String[] args) {
        double numero1 = Double.parseDouble(JOptionPane.showInputDialog("Digite a primeira nota"));
        double numero2 = Double.parseDouble(JOptionPane.showInputDialog("Digite a segunda nota"));

        double soma = numero1 + numero2;
        double media = soma / 2;

                    if (media > 5) {
                        System.out.println("Aprovado! Média: " + media);
                    } else if (media < 5) {
                        System.out.println("Reprovado! Média: " + media);
                    } else {
                        System.out.println("Exame! Média: " + media);
                    }
                }
}