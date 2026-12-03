package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

23) Para o enunciado a seguir foi elaborado um algoritmo em Português Estruturado que contém
erros, identifique os erros no algoritmo apresentado abaixo:

Enunciado: Tendo como dados de entrada o nome, a altura e o sexo (M ou F) de uma pessoa, calcule
e mostre seu peso ideal, utilizando as seguintes fórmulas:

   - para sexo masculino: peso ideal = (72.7 * altura) - 58
   - para sexo feminino: peso ideal = (62.1 * altura) - 44.7

   inicio
      ler nome
      ler sexo
      se sexo = M então
         peso_ideal ← (72.7 * altura) - 58
      senão
         peso_ideal ← (62.1 * altura) - 44.7
      fim_se
      escrever peso_ideal
   fim

RESPOSTA:

1 - A altura não é lida (falta o "ler altura"), mas ela é usada no cálculo.
2 - O M deveria estar entre aspas ("M"). Sem aspas ele é tratado como uma variável e não como o texto M.

O QUE APRENDI NESTE EXERCÍCIO:

1 - Para comparar String não uso ==, uso equals(). O == compara se é o mesmo objeto e não o texto.
    equalsIgnoreCase() compara sem ligar para maiúscula ou minúscula ("m" e "M" ficam iguais).
*/
public class Ex23 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe seu nome: ");
        String nome = entrada.nextLine();
        System.out.println("Informe seu sexo (M ou F): ");
        String sexo = entrada.nextLine();
        System.out.println("Informe sua altura: ");
        double altura = entrada.nextDouble();

        double pesoIdeal;

        if(sexo.equalsIgnoreCase("M")){
            pesoIdeal = (72.7 * altura) - 58;
        }else{
            pesoIdeal = (62.1 * altura) - 44.7;
        }
        System.out.println(nome + ", seu peso ideal é " + pesoIdeal + " kg");
    }
}
