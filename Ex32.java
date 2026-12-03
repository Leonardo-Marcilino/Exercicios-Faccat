package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

32) Ler o nome de 2 times e o número de gols marcados na partida (para cada time). Escrever o nome
do vencedor. Caso não haja vencedor deverá ser impressa a palavra EMPATE.
*/
public class Ex32 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o nome do primeiro time: ");
        String primeiroTime = entrada.nextLine();
        System.out.println("Informe o nome do segundo time: ");
        String segundoTime = entrada.nextLine();
        System.out.println("Informe os gols do " + primeiroTime + ": ");
        int golsPrimeiroTime = entrada.nextInt();
        System.out.println("Informe os gols do " + segundoTime + ": ");
        int golsSegundoTime = entrada.nextInt();

        if(golsPrimeiroTime > golsSegundoTime){
            System.out.println("Vencedor: " + primeiroTime);
        }else if(golsSegundoTime > golsPrimeiroTime){
            System.out.println("Vencedor: " + segundoTime);
        }else{
            System.out.println("EMPATE");
        }
    }
}
