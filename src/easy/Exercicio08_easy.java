package easy;

import javax.swing.*;

public class Exercicio08_easy {
    public static void main(String[] args) {

        double salarioBruto = Double.parseDouble(JOptionPane.showInputDialog("Digite o salário:"));

        double aliquota = 0;
        double aliquota1 = 7.50 / 100;
        double aliquota2 = 15.00 / 100;
        double aliquota3 = 22.50 / 100;
        double aliquota4 = 27.50 / 100;
        double deducao1 = 0;
        double deducao2 = 158.40;
        double deducao3 = 370.40;
        double deducao4 = 651.73;
        double deducao5 = 884.96;
        double salarioLiquido;
        double IR;

        if(salarioBruto<=2112.00){
            IR = (salarioBruto*aliquota) - deducao1;
            salarioLiquido = salarioBruto - IR;
            System.out.println("O salário bruto é:" +salarioBruto);
            System.out.println("O IR é:" +IR);
            System.out.println("O salário líquido é:" +salarioLiquido);
        } //fim do primeiro if
        else if (salarioBruto>=2112.01 && salarioBruto<=2826.65){
            IR = (salarioBruto*aliquota1) - deducao2;
            salarioLiquido = salarioBruto - IR;
            System.out.println("O salário bruto é:" +salarioBruto);
            System.out.println("O IR é:" +IR);
            System.out.println("O salário líquido é:" +salarioLiquido);
        }//fim do segundo if
        else if (salarioBruto>=2826.66 && salarioBruto<=3751.05){
            IR = (salarioBruto*aliquota2) - deducao3;
            salarioLiquido = salarioBruto - IR;
            System.out.println("O salário bruto é:" +salarioBruto);
            System.out.println("O IR é:" +IR);
            System.out.println("O salário líquido é:" +salarioLiquido);
        }//fim do terceiro if
        else if (salarioBruto>=3751.06 && salarioBruto<=4664.68){
            IR = (salarioBruto*aliquota3) - deducao4;
            salarioLiquido = salarioBruto - IR;
            System.out.println("O salário bruto é:" +salarioBruto);
            System.out.println("O IR é:" +IR);
            System.out.println("O salário líquido é:" +salarioLiquido);
        }//fim do quarto if
        else if (salarioBruto>4664.68){
            IR = (salarioBruto*aliquota4) - deducao5;
            salarioLiquido = salarioBruto - IR;
            System.out.println("O salário bruto é:" +salarioBruto);
            System.out.println("O IR é:" +IR);
            System.out.println("O salário líquido é:" +salarioLiquido);
        }//fim
    }//FIM DO MAIN
}//FIM DA CLASSE
