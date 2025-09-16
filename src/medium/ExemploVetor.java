package medium;

import javax.swing.*;

public class ExemploVetor {
    public static void main(String[] args) {

        int [] idades; // declaração array
        idades = new int[3]; //criação de objeto na memoria

        idades [0] = 10; //Integer.parseInt(JOptionPane.showInputDialog("Digite a idade: "));
        idades [1] = 20; //Integer.parseInt(JOptionPane.showInputDialog("Digite a idade: "));
        idades [2] = 30; //Integer.parseInt(JOptionPane.showInputDialog("Digite a idade: "));

        System.out.println("A soma das idades 1 e 2 é: " + (idades[0] + idades[2]));

        for (int i = 0; i < idades.length; i++) {
            System.out.println(idades[i]);

        }



    }
}
