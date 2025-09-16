package easy;

import javax.swing.*;

public class Exercicio02_easy {
    public static void main(String[] args) {

        String palavraUsuario = JOptionPane.showInputDialog("Digite uma palavra:");
              if (palavraUsuario != null) {
                System.out.println("Você digitou: " + palavraUsuario);
            } else{
                  System.out.println("Nenhuma palavra foi digitada");
              }
    }
}
