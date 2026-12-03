package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 3 ao 11 utilizar Operadores Aritméticos (ver capítulo 5)

10) O custo de um carro novo ao consumidor é a soma do custo de fábrica com a porcentagem do
distribuidor e dos impostos (aplicados ao custo de fábrica). Supondo que o percentual do distribuidor
seja de 28% e os impostos de 45%, escrever um algoritmo para ler o custo de fábrica de um carro,
calcular e escrever o custo final ao consumidor.
*/
public class Ex10 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o custo de fábrica do carro: ");
        double custoFabrica = entrada.nextDouble();

        double valorDistribuidor = custoFabrica * 0.28;
        double valorImpostos = custoFabrica * 0.45;
        double custoFinal = custoFabrica + valorDistribuidor + valorImpostos;

        System.out.println("O custo final ao consumidor é R$ " + custoFinal);
    }
}
