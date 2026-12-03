package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 39 ao 43 utilizar Operadores Lógicos (ver capítulo 10):

40) Faça um algoritmo para ler: a descrição do produto (nome), a quantidade adquirida e o preço
unitário. Calcular e escrever o total (total = quantidade adquirida * preço unitário), o desconto e o total
a pagar (total a pagar = total - desconto), sabendo-se que:

   - Se quantidade <= 5 o desconto será de 2%
   - Se quantidade > 5 e quantidade <=10 o desconto será de 3%
   - Se quantidade > 10 o desconto será de 5%

O QUE APRENDI NESTE EXERCÍCIO:

1 - && é o "E" lógico: a condição só é verdadeira se os dois lados forem verdadeiros.
    quantidade > 5 && quantidade <= 10 serve para testar se o valor está numa faixa.
*/
public class Ex40 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe a descrição do produto: ");
        String descricao = entrada.nextLine();
        System.out.println("Informe a quantidade adquirida: ");
        int quantidade = entrada.nextInt();
        System.out.println("Informe o preço unitário: ");
        double precoUnitario = entrada.nextDouble();

        double percentualDesconto;

        if(quantidade <= 5){
            percentualDesconto = 0.02;
        }else if(quantidade > 5 && quantidade <= 10){
            percentualDesconto = 0.03;
        }else{
            percentualDesconto = 0.05;
        }

        double total = quantidade * precoUnitario;
        double desconto = total * percentualDesconto;
        double totalPagar = total - desconto;

        System.out.println("Produto: " + descricao);
        System.out.println("Total: R$ " + total);
        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Total a pagar: R$ " + totalPagar);
    }
}
