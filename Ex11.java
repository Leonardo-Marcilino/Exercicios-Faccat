package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 3 ao 11 utilizar Operadores Aritméticos (ver capítulo 5)

11) Uma revendedora de carros usados paga a seus funcionários vendedores um salário fixo por mês,
mais uma comissão também fixa para cada carro vendido e mais 5% do valor das vendas por ele
efetuadas. Escrever um algoritmo que leia o número de carros por ele vendidos, o valor total de suas
vendas, o salário fixo e o valor que ele recebe por carro vendido. Calcule e escreva o salário final do
vendedor.
*/
public class Ex11 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o número de carros vendidos: ");
        int carrosVendidos = entrada.nextInt();
        System.out.println("Informe o valor total das vendas: ");
        double valorVendas = entrada.nextDouble();
        System.out.println("Informe o salário fixo: ");
        double salarioFixo = entrada.nextDouble();
        System.out.println("Informe o valor recebido por carro vendido: ");
        double valorPorCarro = entrada.nextDouble();

        double salarioFinal = salarioFixo + (carrosVendidos * valorPorCarro) + (valorVendas * 0.05);
        System.out.println("O salário final do vendedor é R$ " + salarioFinal);
    }
}
