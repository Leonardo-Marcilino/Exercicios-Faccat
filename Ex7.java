package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 3 ao 11 utilizar Operadores Aritméticos (ver capítulo 5)

7) Faça um algoritmo que leia a idade de uma pessoa expressa em anos, meses e dias e escreva a idade
dessa pessoa expressa apenas em dias. Considerar ano com 365 dias e mês com 30 dias.
*/
public class Ex7 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe sua idade em anos: ");
        int anos = entrada.nextInt();
        System.out.println("Informe os meses: ");
        int meses = entrada.nextInt();
        System.out.println("Informe os dias: ");
        int dias = entrada.nextInt();

        int idadeEmDias = (anos * 365) + (meses * 30) + dias;
        System.out.println("Sua idade em dias é: " + idadeEmDias);
    }
}
