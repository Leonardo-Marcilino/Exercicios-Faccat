package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 12 e 13 utilizar Horizontalização (ver capítulo 7)

13) Faça um algoritmo que leia três notas de um aluno, calcule e escreva a média final deste aluno.
Considerar que a média é ponderada e que o peso das notas é 2, 3 e 5. Fórmula para o cálculo da média
final é:

                 n1 * 2 + n2 * 3 + n3 * 5
   mediafinal = --------------------------
                            10
*/
public class Ex13 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a 1° nota: ");
        double primeiraNota = entrada.nextDouble();
        System.out.println("Informe a 2° nota: ");
        double segundaNota = entrada.nextDouble();
        System.out.println("Informe a 3° nota: ");
        double terceiraNota = entrada.nextDouble();

        double mediaFinal = (primeiraNota * 2 + segundaNota * 3 + terceiraNota * 5) / 10;
        System.out.println("A média final é: " + mediaFinal);
    }
}
