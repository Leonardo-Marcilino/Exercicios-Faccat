package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

21) Ler a hora de início e a hora de fim de um jogo de Xadrez (considere apenas horas inteiras, sem os
minutos) e calcule a duração do jogo em horas, sabendo-se que o tempo máximo de duração do jogo é
de 24 horas e que o jogo pode iniciar em um dia e terminar no dia seguinte.

O QUE APRENDI NESTE EXERCÍCIO:

1 -
2 -
*/
public class Ex21 {

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o horário de início da partida: ");
        int inicioPartida = entrada.nextInt();
        System.out.println("Informe o horário de encerramento: ");
        int encerramentoPartida = entrada.nextInt();

        int duracaoPartida;

        if(inicioPartida >= encerramentoPartida ){
            duracaoPartida = (24 - inicioPartida) + encerramentoPartida;
        }else{
            duracaoPartida = encerramentoPartida - inicioPartida;
        }
        System.out.println("A partida durou " + duracaoPartida + " horas");
    }
}
