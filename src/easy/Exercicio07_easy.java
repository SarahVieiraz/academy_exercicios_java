package easy;

import javax.swing.*;

public class Exercicio07_easy {

    public static void main(String[] args) {
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite o salário:"));

        double aliquota1 = 7.50 / 100;
        double aliquota2 = 9.00 / 100;
        double aliquota3 = 12.00 / 100;
        double aliquota4 = 14.00 / 100;
        double inss;
        if (salario <= 1320) {
            inss = aliquota1 * salario;
            System.out.println("Valor do INSS:" + inss);
        } else if (salario >= 1320.01 && salario <= 2571.29) {
            inss = aliquota2 * salario;
            System.out.println("Valor do INSS:" + inss);
        } else if (salario >= 2571.30 && salario <= 3856.94) {
            inss = aliquota3 * salario;
            System.out.println("Valor do INSS:" + inss);
        }else if (salario >= 3856.94 && salario <= 7507.49) {
            inss = aliquota4 * salario;
            System.out.println("Valor do INSS:" + inss);
        }else
            inss = 1051.84;
            System.out.println("Valor do INSS:" + inss);
    }
}



