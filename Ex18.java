package exerciciosFacu.faccat;

import java.util.Arrays;
import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

18) Ler o ano atual e o ano de nascimento de uma pessoa. Escrever uma mensagem que diga se ela
poderá ou não votar este ano (não é necessário considerar o mês em que a pessoa nasceu).

O QUE APRENDI NESTE EXERCÍCIO:

1 -
2 -
*/
public class Ex18 {

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe seu ano de nascimento: ");
        int anoNascimento = entrada.nextInt();
        System.out.println("Agora informe o ano atual: ");
        int anoAtual = entrada.nextInt();

        if((anoAtual - anoNascimento) > 16 ){
            System.out.println("Você pode votar esse ano!");
        }else{
            System.out.println("Você não pode votar esse ano!");
        }
    }
}
