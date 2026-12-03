package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

30) Ler 3 valores (considere que não serão informados valores iguais) e escrevê-los em ordem
crescente.
*/
public class Ex30 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int valores[];
        valores = new int[3];
        for(int contadora = 0; contadora < 3; contadora++){
            System.out.println("Informe o " + (contadora + 1) + "° número:");
            valores[contadora] = entrada.nextInt();
        }

        int auxiliar;

        if(valores[0] > valores[1]){
            auxiliar = valores[0];
            valores[0] = valores[1];
            valores[1] = auxiliar;
        }
        if(valores[0] > valores[2]){
            auxiliar = valores[0];
            valores[0] = valores[2];
            valores[2] = auxiliar;
        }
        if(valores[1] > valores[2]){
            auxiliar = valores[1];
            valores[1] = valores[2];
            valores[2] = auxiliar;
        }
        System.out.println("Ordem crescente: " + valores[0] + ", " + valores[1] + ", " + valores[2]);
    }
}
