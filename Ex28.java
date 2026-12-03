package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

28) Ler 3 valores (considere que não serão informados valores iguais) e escrever o maior deles.
*/
public class Ex28 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int valores[];
        valores = new int[3];
        for(int contadora = 0; contadora < 3; contadora++){
            System.out.println("Informe o " + (contadora + 1) + "° número:");
            valores[contadora] = entrada.nextInt();
        }

        int maior;

        if(valores[0] > valores[1]){
            if(valores[0] > valores[2]){
                maior = valores[0];
            }else{
                maior = valores[2];
            }
        }else{
            if(valores[1] > valores[2]){
                maior = valores[1];
            }else{
                maior = valores[2];
            }
        }
        System.out.println("O maior valor é: " + maior);
    }
}
