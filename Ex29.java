package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

29) Ler 3 valores (considere que não serão informados valores iguais) e escrever a soma dos 2
maiores.
*/
public class Ex29 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int valores[];
        valores = new int[3];
        for(int contadora = 0; contadora < 3; contadora++){
            System.out.println("Informe o " + (contadora + 1) + "° número:");
            valores[contadora] = entrada.nextInt();
        }

        int menor;

        if(valores[0] < valores[1]){
            if(valores[0] < valores[2]){
                menor = valores[0];
            }else{
                menor = valores[2];
            }
        }else{
            if(valores[1] < valores[2]){
                menor = valores[1];
            }else{
                menor = valores[2];
            }
        }
        int somaDosMaiores = valores[0] + valores[1] + valores[2] - menor;
        System.out.println("A soma dos 2 maiores é: " + somaDosMaiores);
    }
}
