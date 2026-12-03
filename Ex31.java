package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

31) Ler 3 valores (A, B e C) representando as medidas dos lados de um triângulo e escrever se formam
ou não um triângulo. OBS: para formar um triângulo, o valor de cada lado deve ser menor que a soma
dos outros 2 lados.
*/
public class Ex31 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o lado A: ");
        double ladoA = entrada.nextDouble();
        System.out.println("Informe o lado B: ");
        double ladoB = entrada.nextDouble();
        System.out.println("Informe o lado C: ");
        double ladoC = entrada.nextDouble();

        String mensagem = "Não formam um triângulo!";

        if(ladoA < ladoB + ladoC){
            if(ladoB < ladoA + ladoC){
                if(ladoC < ladoA + ladoB){
                    mensagem = "Formam um triângulo!";
                }
            }
        }
        System.out.println(mensagem);
    }
}
