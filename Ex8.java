package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 3 ao 11 utilizar Operadores Aritméticos (ver capítulo 5)

8) Escreva um algoritmo para ler o número total de eleitores de um município, o número de votos
brancos, nulos e válidos. Calcular e escrever o percentual que cada um representa em relação ao total
de eleitores.
*/
public class Ex8 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o número total de eleitores: ");
        int totalEleitores = entrada.nextInt();
        System.out.println("Informe o número de votos brancos: ");
        int votosBrancos = entrada.nextInt();
        System.out.println("Informe o número de votos nulos: ");
        int votosNulos = entrada.nextInt();
        System.out.println("Informe o número de votos válidos: ");
        int votosValidos = entrada.nextInt();

        double percentualBrancos = votosBrancos * 100.0 / totalEleitores;
        double percentualNulos = votosNulos * 100.0 / totalEleitores;
        double percentualValidos = votosValidos * 100.0 / totalEleitores;

        System.out.println("Brancos: " + percentualBrancos + "%");
        System.out.println("Nulos: " + percentualNulos + "%");
        System.out.println("Válidos: " + percentualValidos + "%");
    }
}
