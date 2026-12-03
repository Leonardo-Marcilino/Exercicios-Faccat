package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 39 ao 43 utilizar Operadores Lógicos (ver capítulo 10):

41) Faça um algoritmo para ler as 3 notas obtidas por um aluno nas 3 verificações e a média dos
exercícios que fazem parte da avaliação. Calcular a média de aproveitamento, usando a fórmula abaixo
e escrever o conceito do aluno de acordo com a tabela de conceitos mais abaixo:

                               N1 + N2 * 2 + N3 * 3 + Média_dos_Exercícios
   Média_de_Aproveitamento = ---------------------------------------------
                                                  7

A atribuição de conceitos obedece a tabela abaixo:

   Média de Aproveitamento     Conceito
   > = 9,0                        A
   > = 7,5 e < 9,0                B
   > = 6,0 e < 7,5                C
   < 6,0                          D
*/
public class Ex41 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a 1° nota: ");
        double primeiraNota = entrada.nextDouble();
        System.out.println("Informe a 2° nota: ");
        double segundaNota = entrada.nextDouble();
        System.out.println("Informe a 3° nota: ");
        double terceiraNota = entrada.nextDouble();
        System.out.println("Informe a média dos exercícios: ");
        double mediaExercicios = entrada.nextDouble();

        double mediaAproveitamento = (primeiraNota + segundaNota * 2 + terceiraNota * 3 + mediaExercicios) / 7;
        String conceito;

        if(mediaAproveitamento >= 9){
            conceito = "A";
        }else if(mediaAproveitamento >= 7.5 && mediaAproveitamento < 9){
            conceito = "B";
        }else if(mediaAproveitamento >= 6 && mediaAproveitamento < 7.5){
            conceito = "C";
        }else{
            conceito = "D";
        }
        System.out.println("Média de aproveitamento: " + mediaAproveitamento);
        System.out.println("Conceito: " + conceito);
    }
}
