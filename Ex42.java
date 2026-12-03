package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 39 ao 43 utilizar Operadores Lógicos (ver capítulo 10):

42) Uma empresa quer verificar se um empregado está qualificado para a aposentadoria ou não. Para
estar em condições, um dos seguintes requisitos deve ser satisfeito:

   - Ter no mínimo 65 anos de idade.
   - Ter trabalhado no mínimo 30 anos.
   - Ter no mínimo 60 anos e ter trabalhado no mínimo 25 anos.

Com base nas informações acima, faça um algoritmo que leia: o número do empregado (código), o ano
de seu nascimento e o ano de seu ingresso na empresa. O programa deverá escrever a idade e o tempo
de trabalho do empregado e a mensagem 'Requerer aposentadoria' ou 'Não requerer'.

O QUE APRENDI NESTE EXERCÍCIO:

1 - || é o "OU" lógico: a condição é verdadeira se pelo menos um dos lados for verdadeiro.
2 - Posso misturar && e || usando parênteses para separar as regras, como na terceira condição.
*/
public class Ex42 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o código do empregado: ");
        int codigo = entrada.nextInt();
        System.out.println("Informe o ano de nascimento: ");
        int anoNascimento = entrada.nextInt();
        System.out.println("Informe o ano de ingresso na empresa: ");
        int anoIngresso = entrada.nextInt();
        System.out.println("Agora informe o ano atual: ");
        int anoAtual = entrada.nextInt();

        int idade = anoAtual - anoNascimento;
        int tempoTrabalho = anoAtual - anoIngresso;

        System.out.println("Empregado: " + codigo);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Tempo de trabalho: " + tempoTrabalho + " anos");

        if(idade >= 65 || tempoTrabalho >= 30 || (idade >= 60 && tempoTrabalho >= 25)){
            System.out.println("Requerer aposentadoria");
        }else{
            System.out.println("Não requerer");
        }
    }
}
