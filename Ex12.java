package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 12 e 13 utilizar Horizontalização (ver capítulo 7)

12) Escreva um algoritmo para ler uma temperatura em graus Fahrenheit, calcular e escrever o valor
correspondente em graus Celsius (baseado na fórmula abaixo):

     C        F - 32
   ----- = ---------
     5          9

Observação: Para testar se a sua resposta está correta saiba que 100ºC = 212F
*/
public class Ex12 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a temperatura em Fahrenheit: ");
        double fahrenheit = entrada.nextDouble();

        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.println("A temperatura em Celsius é: " + celsius);
    }
}
