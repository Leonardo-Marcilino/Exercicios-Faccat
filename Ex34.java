package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

34) Seja o seguinte algoritmo:

   início
      ler x
      ler y
      z ← (x*y) + 5
      se z <= 0 então
         resposta ← "A"
      senão
         se z <= 100 então
            resposta ← "B"
         senão
            resposta ← "C"
         fim_se
      fim_se
      escrever z, resposta
   fim

Faça um teste de mesa e complete o quadro a seguir para os seguintes valores:

   X     Y     Z     Resposta
   3     2
   150   3

RESPOSTA (teste de mesa):

   X     Y     Z     Resposta
   3     2     11    B
   150   3     455   C
*/
public class Ex34 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o valor de X: ");
        int x = entrada.nextInt();
        System.out.println("Informe o valor de Y: ");
        int y = entrada.nextInt();

        int z = (x * y) + 5;
        String resposta;

        if(z <= 0){
            resposta = "A";
        }else{
            if(z <= 100){
                resposta = "B";
            }else{
                resposta = "C";
            }
        }
        System.out.println("Z: " + z + "\nResposta: " + resposta);
    }
}
