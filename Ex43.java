package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 39 ao 43 utilizar Operadores Lógicos (ver capítulo 10):

43) Seja o seguinte algoritmo:

   inicio
      ler a, b, c
      se (a < b+c) e (b < a+c) e (c < a+b) então
         se (a=b) e (b=c) então
            mens ← "Triângulo Equilátero"
         senão
            se (a=b) ou (b=c) ou (a=c) então
               mens ← "Triângulo Isósceles"
            senão
               mens ← "Triângulo Escaleno"
            fim_se
         fim_se
      senão
         mens ← "Não é possível formar um triângulo"
      fim_se
      escrever mens
   fim

Faça um teste de mesa e complete o quadro a seguir para os seguintes valores das variáveis:

   a   b   c   Mens
   1   2   3
   3   4   5
   2   2   4
   4   4   4
   5   3   3

RESPOSTA (teste de mesa):

   a   b   c   Mens
   1   2   3   Não é possível formar um triângulo
   3   4   5   Triângulo Escaleno
   2   2   4   Não é possível formar um triângulo
   4   4   4   Triângulo Equilátero
   5   3   3   Triângulo Isósceles
*/
public class Ex43 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o valor de A: ");
        int a = entrada.nextInt();
        System.out.println("Informe o valor de B: ");
        int b = entrada.nextInt();
        System.out.println("Informe o valor de C: ");
        int c = entrada.nextInt();

        String mensagem;

        if((a < b + c) && (b < a + c) && (c < a + b)){
            if((a == b) && (b == c)){
                mensagem = "Triângulo Equilátero";
            }else{
                if((a == b) || (b == c) || (a == c)){
                    mensagem = "Triângulo Isósceles";
                }else{
                    mensagem = "Triângulo Escaleno";
                }
            }
        }else{
            mensagem = "Não é possível formar um triângulo";
        }
        System.out.println(mensagem);
    }
}
