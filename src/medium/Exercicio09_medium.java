package medium;

import javax.swing.*;
import java.util.Random;

public class Exercicio09_medium {
    public static void main(String[] args) {
        String [] nomeAlunos = new String [6];
        int [] numeroAlunos = new int [6];

        Random random = new Random();

        for (int i = 0; i < nomeAlunos.length; i++) {
            nomeAlunos [i] = JOptionPane.showInputDialog("Digite um nome para o: "+ (i+1) + " ° aluno: ");
            numeroAlunos[i] = random.nextInt(100);
        }
        if (nomeAlunos[0] == null || nomeAlunos[0].isEmpty()) {
            System.out.println("Não há alunos");

        }else {
            for (int i = 0; i < nomeAlunos.length; i++) {
                System.out.println("Nome do Aluno: " + nomeAlunos[i] + " número: " + numeroAlunos[i]);

            }

        }

    }
}
