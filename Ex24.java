package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

24) Ler o salário fixo e o valor das vendas efetuadas pelo vendedor de uma empresa. Sabendo-se que
ele recebe uma comissão de 3% sobre o total das vendas até R$ 1.500,00 mais 5% sobre o que
ultrapassar este valor, calcular e escrever o seu salário total.
*/
public class Ex24 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o salário fixo: ");
        double salarioFixo = entrada.nextDouble();
        System.out.println("Informe o valor das vendas: ");
        double valorVendas = entrada.nextDouble();

        double comissao;

        if(valorVendas <= 1500){
            comissao = valorVendas * 0.03;
        }else{
            comissao = (1500 * 0.03) + ((valorVendas - 1500) * 0.05);
        }
        double salarioTotal = salarioFixo + comissao;
        System.out.println("O salário total é R$ " + salarioTotal);
    }
}
