package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

26) Faça um algoritmo para ler: quantidade atual em estoque, quantidade máxima em estoque e
quantidade mínima em estoque de um produto. Calcular e escrever a quantidade média ((quantidade
média = quantidade máxima + quantidade mínima)/2). Se a quantidade em estoque for maior ou igual
a quantidade média escrever a mensagem 'Não efetuar compra', senão escrever a mensagem 'Efetuar
compra'.
*/
public class Ex26 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a quantidade atual em estoque: ");
        int quantidadeAtual = entrada.nextInt();
        System.out.println("Informe a quantidade máxima em estoque: ");
        int quantidadeMaxima = entrada.nextInt();
        System.out.println("Informe a quantidade mínima em estoque: ");
        int quantidadeMinima = entrada.nextInt();

        double quantidadeMedia = (quantidadeMaxima + quantidadeMinima) / 2.0;
        System.out.println("A quantidade média é: " + quantidadeMedia);

        if(quantidadeAtual >= quantidadeMedia){
            System.out.println("Não efetuar compra");
        }else{
            System.out.println("Efetuar compra");
        }
    }
}
