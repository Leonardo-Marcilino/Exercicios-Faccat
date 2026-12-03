package exerciciosFacu.faccat;
import java.util.Scanner;

/*
1) Escreva um algoritmo que armazene o valor 10 em uma variável A e o valor 20 em uma variável B.
A seguir (utilizando apenas atribuições entre variáveis) troque os seus conteúdos fazendo com que o
valor que está em A passe para B e vice-versa. Ao final, escrever os valores que ficaram armazenados
nas variáveis.

O QUE APRENDI NESTE EXERCÍCIO:

1 -
2 -
*/
public class Ex1 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Insira um valor: ");
        int primeiroValor = entrada.nextInt();
        System.out.println("Insira o próximo valor: ");
        int segundoValor = entrada.nextInt();
        int terceiroValor;

        terceiroValor = primeiroValor;
        primeiroValor = segundoValor;
        segundoValor = terceiroValor;
        System.out.println("O primeiro valor agora é o segundo: " + primeiroValor +
                "\nO segundo valor agora é o primeiro: " + segundoValor);
    }
}

