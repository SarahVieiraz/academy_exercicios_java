package easy;

import javax.swing.*;

public class Exercicio09_easy {
    public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro"));
        int multiplicador = 0; // Inicializa o multiplicador

        System.out.println("\n--- Tabuada do " + numero + " ---");
        if (numero<=0 || numero>10){
            System.out.println("numero digitado inválido");
        }else

        while (numero<=10 && numero>=1) {
            while (multiplicador <= 10) { // Continua enquanto o multiplicador for menor ou igual a 10
                int resultado = numero * multiplicador;
                System.out.println(numero + " x " + multiplicador + " = " + resultado);
                multiplicador++; // Incrementa o multiplicador

            }
        }

        }
               }
