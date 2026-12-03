package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

22) A jornada de trabalho semanal de um funcionário é de 40 horas. O funcionário que trabalhar mais
de 40 horas receberá hora extra, cujo cálculo é o valor da hora regular com um acréscimo de 50%.
Escreva um algoritmo que leia o número de horas trabalhadas em um mês, o salário por hora e escreva
o salário total do funcionário, que deverá ser acrescido das horas extras, caso tenham sido trabalhadas
(considere que o mês possua 4 semanas exatas).
*/
public class Ex22 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o número de horas trabalhadas no mês: ");
        double horasTrabalhadas = entrada.nextDouble();
        System.out.println("Informe o salário por hora: ");
        double salarioHora = entrada.nextDouble();

        double horasNormais = 40 * 4;
        double salarioTotal;

        if(horasTrabalhadas > horasNormais){
            double horasExtras = horasTrabalhadas - horasNormais;
            salarioTotal = (horasNormais * salarioHora) + (horasExtras * salarioHora * 1.5);
        }else{
            salarioTotal = horasTrabalhadas * salarioHora;
        }
        System.out.println("O salário total é R$ " + salarioTotal);
    }
}
