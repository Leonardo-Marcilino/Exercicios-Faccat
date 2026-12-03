package exerciciosFacu.faccat;
import java.util.Scanner;
/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

15) Ler um valor e escrever se é positivo ou negativo (considere o valor zero como positivo).

O QUE APRENDI NESTE EXERCÍCIO:

1 -
2 -
*/
public class Ex15 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um numero e descubra se é negativo ou positivo: ");
        int numero = entrada.nextInt();
        if(numero >= 0){
            System.out.println("O numero é positivo!");
        }else{
            System.out.println("O numero é negativo!");
        }
    }
}
