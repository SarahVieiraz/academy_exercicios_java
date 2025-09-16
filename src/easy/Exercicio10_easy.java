package easy;

import javax.swing.*;

public class Exercicio10_easy {
    public static void main(String[] args) {
        double investimento = Double.parseDouble(JOptionPane.showInputDialog("Digite o salárvalor do investimento:"));

        double juros = (investimento * 0.12) * 10;
        double taxaJuros = 0.12*10;
        double InvestJuros = juros + investimento;
        System.out.println("O valor total de juros em 10 anos é: " + juros);
        System.out.println("O valor total com juros em 10 anos é: " + InvestJuros);
        System.out.println("O investimento foi de: " + investimento);
        System.out.println("A taxa de juros acumulada foi de: " +taxaJuros);
    }
}
