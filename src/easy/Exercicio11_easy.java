package easy;

import javax.swing.*;

public class Exercicio11_easy {
    public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro"));

        for (int i=0; i<=99; i++){
            numero = numero +2;
            System.out.println("Interação " +i +" O valor da soma é: " +numero);
        }


        System.out.println("Processo finalizado");


    }
}
