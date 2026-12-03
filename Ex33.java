package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

33) Ler dois valores e imprimir uma das três mensagens a seguir:

   ‘Números iguais’, caso os números sejam iguais
   ‘Primeiro é maior’, caso o primeiro seja maior que o segundo;
   ‘Segundo maior’, caso o segundo seja maior que o primeiro.
*/
public class Ex33 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o primeiro valor: ");
        int primeiroValor = entrada.nextInt();
        System.out.println("Informe o segundo valor: ");
        int segundoValor = entrada.nextInt();

        if(primeiroValor == segundoValor){
            System.out.println("Números iguais");
        }else if(primeiroValor > segundoValor){
            System.out.println("Primeiro é maior");
        }else{
            System.out.println("Segundo maior");
        }
    }
}
