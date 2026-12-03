package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 3 ao 11 utilizar Operadores Aritméticos (ver capítulo 5)

9) Escreva um algoritmo para ler o salário mensal atual de um funcionário e o percentual de reajuste.
Calcular e escrever o valor do novo salário.
*/
public class Ex9 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o salário atual: ");
        double salario = entrada.nextDouble();
        System.out.println("Informe o percentual de reajuste: ");
        double percentualReajuste = entrada.nextDouble();

        double novoSalario = salario + (salario * percentualReajuste / 100);
        System.out.println("O novo salário é R$ " + novoSalario);
    }
}
