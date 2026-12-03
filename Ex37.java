package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

37) Uma fruteira está vendendo frutas com a seguinte tabela de preços:

              Até 5 Kg           Acima de 5 Kg
   Morango    R$ 2,50 por Kg     R$ 2,20 por Kg
   Maçã       R$ 1,80 por Kg     R$ 1,50 por Kg

Se o cliente comprar mais de 8 Kg em frutas ou o valor total da compra ultrapassar R$ 25,00, receberá
ainda um desconto de 10% sobre este total. Escreva um algoritmo para ler a quantidade (em Kg) de
morangos e a quantidade (em Kg) de maças adquiridas e escreva o valor a ser pago pelo cliente.
*/
public class Ex37 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a quantidade de morangos (Kg): ");
        double kgMorango = entrada.nextDouble();
        System.out.println("Informe a quantidade de maçãs (Kg): ");
        double kgMaca = entrada.nextDouble();

        double precoMorango;
        double precoMaca;

        if(kgMorango <= 5){
            precoMorango = 2.50;
        }else{
            precoMorango = 2.20;
        }

        if(kgMaca <= 5){
            precoMaca = 1.80;
        }else{
            precoMaca = 1.50;
        }

        double valorTotal = (kgMorango * precoMorango) + (kgMaca * precoMaca);

        if(kgMorango + kgMaca > 8){
            valorTotal = valorTotal - (valorTotal * 0.10);
        }else if(valorTotal > 25){
            valorTotal = valorTotal - (valorTotal * 0.10);
        }
        System.out.println("O valor a pagar é R$ " + valorTotal);
    }
}
