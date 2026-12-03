package exerciciosFacu.faccat;
import java.util.Scanner;
import java.util.Arrays;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

17) Ler as notas da 1a. e 2a. avaliações de um aluno. Calcular a média aritmética simples e escrever
uma mensagem que diga se o aluno foi ou não aprovado (considerar que nota igual ou maior que 6 o
aluno é aprovado). Escrever também a média calculada.

O QUE APRENDI NESTE EXERCÍCIO:

1 - Inicialização do array com tamanho 2. Eu declarei o array dentro da classe (float notas[];), mas
    declarar não é o mesmo que criar: enquanto eu não faço "new float[2]", a variável vale null. Para
    usar, precisei inicializar o array e definir o tamanho dele; senão aparece o erro:
    Exception in thread "main" java.lang.NullPointerException: Cannot store to float array because
    "aluno01.notas" is null at faccat.Ex17.main(Ex17.java:44)
    (aprendi fazendo este exercício).

2 - Quando eu inicializo um array, por exemplo: aluno01.notas = new float[2]; e tento imprimir com
    System.out.println(aluno01.notas), aparece algo como:
    [F@1218025c   (em vez das notas guardadas em aluno01.notas)

Esse comportamento acontece porque estou tentando imprimir um array nativo do Java (como float[] ou
double[]) diretamente. Em Java, os arrays não possuem um método toString() amigável. Quando faço
System.out.println(aluno01.notas), o Java imprime uma representação técnica do objeto:
• [ : indica que é um array.
• F : significa que o tipo dos dados dentro dele é float (se fosse D seria double, se fosse I seria int).
• @1218025c : é o hashCode do objeto em hexadecimal - um número que identifica aquele objeto
  (não é exatamente o endereço de memória, mas serve para diferenciar um array de outro).

Opção 1 (mais rápida): usar Arrays.toString(aluno01.notas) -> imprime [7.5, 8.0]
Opção 2: utilizar um for para apresentar item por item:
for (float nota : aluno01.notas) {
    System.out.println("Nota: " + nota);
}

Saída esperada (exemplo com as notas 7.5 e 8.0):
Nota: 7.5
Nota: 8.0

*/

public class Ex17 {
    static class Aluno{
        String nome;
        float notas[];
        float somaNota;
        int qtdNotas;
        float media;

        void calcularMedia(){
            for(float nota : notas){
                somaNota += nota;
                qtdNotas++;
            }
            media = somaNota / qtdNotas;
            if(media >= 6){
                System.out.println(nome + " você está aprovado!");
                System.out.println("Suas notas foram " + Arrays.toString(notas));
                System.out.println("Sua média foi " + media);
            }else{
                System.out.println(nome + " você está reprovado!");
                System.out.println("Suas notas foram " + Arrays.toString(notas));
                System.out.println("Sua média foi " + media);
            }

        }
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Aluno aluno01 = new Aluno();

        aluno01.notas = new float[2];

        System.out.println("Informe seu nome: ");

        aluno01.nome = entrada.nextLine();
        for(int i = 0; i < 2; i++){
            System.out.println("Informe a " + (i + 1)  + "° nota: ");
            aluno01.notas[i] = entrada.nextFloat();
        }
        aluno01.calcularMedia();

    }
}
