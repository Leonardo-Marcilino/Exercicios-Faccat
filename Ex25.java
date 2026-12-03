package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

25) Faça um algoritmo para ler: número da conta do cliente, saldo, débito e crédito. Após, calcular e
escrever o saldo atual (saldo atual = saldo - débito + crédito). Também testar se saldo atual for maior
ou igual a zero escrever a mensagem 'Saldo Positivo', senão escrever a mensagem 'Saldo Negativo'.
*/
public class Ex25 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o número da conta: ");
        int numeroConta = entrada.nextInt();
        System.out.println("Informe o saldo: ");
        double saldo = entrada.nextDouble();
        System.out.println("Informe o débito: ");
        double debito = entrada.nextDouble();
        System.out.println("Informe o crédito: ");
        double credito = entrada.nextDouble();

        double saldoAtual = saldo - debito + credito;
        System.out.println("Conta " + numeroConta + " - Saldo atual: R$ " + saldoAtual);

        if(saldoAtual >= 0){
            System.out.println("Saldo Positivo");
        }else{
            System.out.println("Saldo Negativo");
        }
    }
}
