package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

36) Escreva um algoritmo que leia as idades de 2 homens e de 2 mulheres (considere que as idades
dos homens serão sempre diferentes entre si, bem como as das mulheres). Calcule e escreva a soma
das idades do homem mais velho com a mulher mais nova, e o produto das idades do homem mais
novo com a mulher mais velha.
*/
public class Ex36 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a idade do 1° homem: ");
        int primeiroHomem = entrada.nextInt();
        System.out.println("Informe a idade do 2° homem: ");
        int segundoHomem = entrada.nextInt();
        System.out.println("Informe a idade da 1° mulher: ");
        int primeiraMulher = entrada.nextInt();
        System.out.println("Informe a idade da 2° mulher: ");
        int segundaMulher = entrada.nextInt();

        int homemMaisVelho;
        int homemMaisNovo;
        int mulherMaisVelha;
        int mulherMaisNova;

        if(primeiroHomem > segundoHomem){
            homemMaisVelho = primeiroHomem;
            homemMaisNovo = segundoHomem;
        }else{
            homemMaisVelho = segundoHomem;
            homemMaisNovo = primeiroHomem;
        }

        if(primeiraMulher > segundaMulher){
            mulherMaisVelha = primeiraMulher;
            mulherMaisNova = segundaMulher;
        }else{
            mulherMaisVelha = segundaMulher;
            mulherMaisNova = primeiraMulher;
        }

        System.out.println("Soma do homem mais velho com a mulher mais nova: " + (homemMaisVelho + mulherMaisNova));
        System.out.println("Produto do homem mais novo com a mulher mais velha: " + (homemMaisNovo * mulherMaisVelha));
    }
}
