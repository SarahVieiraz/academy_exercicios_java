package medium;

import javax.swing.*;

public class Exercicio06_medium {
    public static void main(String[] args) {

        int numeros = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        int fatorial = 1;


       if (numeros < 0){
           System.out.println("Não definido para negativos");

        } else {
           for (int i = 1; i <= numeros ; i++) {
               fatorial = fatorial * i;
           }
            System.out.println("O fatorial de "+ numeros + " é igual a: " + fatorial);
       }

        }
}
