package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

27) Ler um valor e escrever se é positivo, negativo ou zero.
*/
public class Ex27 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe um valor: ");
        int valor = entrada.nextInt();

        if(valor > 0){
            System.out.println("O valor é positivo!");
        }else if(valor < 0){
            System.out.println("O valor é negativo!");
        }else{
            System.out.println("O valor é zero!");
        }
    }
}
