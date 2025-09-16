package medium;

import javax.swing.*;

public class Exercicio02_medium {
        public static void main(String[] args) {

            // Solicita o valor do investimento inicial
            double investimentoInicial = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor do investimento:"));

            // Taxa de juros (12% ao ano)
            double taxaJuros = 0.12;
            int anos = 10;

            // Cálculo dos juros compostos
            double valorFinal = investimentoInicial * Math.pow(1 + taxaJuros, anos);
            double jurosAcumulados = valorFinal - investimentoInicial;

            // Exibe os resultados
            System.out.println("\nHistórico do Usuário: Cálculo de Investimento com Juros Compostos");
            System.out.println("Investimento inicial: R$" + String.format("%.2f", investimentoInicial));
            System.out.println("Taxa de juros: 12% ao ano");
            System.out.println("Período: " + anos + " anos");
            System.out.println("Fórmula utilizada: valor final = investimento inicial * (1 + taxa)^anos");
            System.out.println("Cálculo: 1º ano = (" + investimentoInicial + " * 0.12) + " + investimentoInicial + " = " +
                    String.format("%.2f", investimentoInicial * (1 + taxaJuros)));
            System.out.println("... e assim por diante até o " + anos + "º ano");
            System.out.println("Valor dos juros acumulados: R$" + String.format("%.2f", jurosAcumulados));
            System.out.println("Valor final do investimento: R$" + String.format("%.2f", valorFinal));

        }
    }
