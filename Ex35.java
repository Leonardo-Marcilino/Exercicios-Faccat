package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

35) Um posto está vendendo combustíveis com a seguinte tabela de descontos:

   Álcool     até 20 litros, desconto de 3% por litro
              acima de 20 litros, desconto de 5% por litro
   Gasolina   até 20 litros, desconto de 4% por litro
              acima de 20 litros, desconto de 6% por litro

Escreva um algoritmo que leia o número de litros vendidos e o tipo de combustível (codificado da
seguinte forma: A-álcool, G-gasolina), calcule e imprima o valor a ser pago pelo cliente sabendo-se
que o preço do litro da gasolina é R$ 3,30 e o preço do litro do álcool é R$ 2,90.
*/
public class Ex35 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o tipo de combustível (A-álcool, G-gasolina): ");
        String tipoCombustivel = entrada.nextLine();
        System.out.println("Informe a quantidade de litros: ");
        double litros = entrada.nextDouble();

        double precoLitro;
        double desconto;

        if(tipoCombustivel.equalsIgnoreCase("A")){
            precoLitro = 2.90;
            if(litros <= 20){
                desconto = 0.03;
            }else{
                desconto = 0.05;
            }
        }else{
            precoLitro = 3.30;
            if(litros <= 20){
                desconto = 0.04;
            }else{
                desconto = 0.06;
            }
        }
        double valorPagar = litros * (precoLitro - (precoLitro * desconto));
        System.out.println("O valor a pagar é R$ " + valorPagar);
    }
}
