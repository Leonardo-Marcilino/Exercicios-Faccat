package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

19) Ler dois valores (considere que não serão lidos valores iguais) e escrever o maior deles.

O QUE APRENDI NESTE EXERCÍCIO:

1 -
2 -
*/
public class Ex19 {

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int valores[];
        valores = new int[2];
        for(int contadora = 0; contadora < 2; contadora++){
            System.out.println("Informe o " + (contadora+1) + "° número:");
            valores[contadora] = entrada.nextInt();
            if(valores[0] == valores[1]){
                while(valores[0] == valores[1]){
                    System.out.println("Os segundo valor não pode ser igual ao primeiro");
                    System.out.println("Informe outro valor, porfavor!");
                    valores[contadora] = entrada.nextInt();
                }
            }
        }
      if(valores[0] > valores[1]){
          System.out.println("O primeiro valor: " + valores[0] + " é maior!");
      }else{
          System.out.println("O segundo valor: " + valores[1] + " é maior!");
      }
    }
}
