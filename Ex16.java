package exerciciosFacu.faccat;
import java.util.Scanner;

/*
Exercícios 14 ao 26 utilizar estrutura de Seleção e Operadores Relacionais (ver capítulos 8 e 9)

16) As maçãs custam R$ 1,30 cada se forem compradas menos de uma dúzia, e R$ 1,00 se forem
compradas pelo menos 12. Escreva um programa que leia o número de maçãs compradas, calcule e
escreva o custo total da compra.

O QUE APRENDI NESTE EXERCÍCIO:

1 -
2 -
*/

public class Ex16 {
    static class Fruta{
        String fruta;
        float valor;
    }

    static class Caixa{
        String item;
        int quantidadeItem;
        float valorItem;
        double valorTotal;

        private Fruta maca;
        public Caixa(Fruta maca) {
            this.maca = maca; // Instanciando o objeto
        }

        void valorAPagar(){
            if(quantidadeItem < 12 ){
                valorTotal =  this.maca.valor * quantidadeItem;
                System.out.println("O valor total da compra é de R$" + valorTotal);
            }else {
                valorTotal = Math.round((this.maca.valor - 0.3f) * quantidadeItem);
                System.out.println("O valor total da compra é de R$ " + valorTotal + " " + (this.maca.valor - 0.3));
            }
        }
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Fruta maca = new Fruta();
        maca.fruta = "Maça";
        maca.valor = 1.30f;


        Caixa caixa01 = new Caixa(maca);
        caixa01.item = maca.fruta;
        caixa01.valorItem = maca.valor;

        System.out.println("Informe a quantidade de maças que deseja comprar: ");
        caixa01.quantidadeItem = entrada.nextInt();
        caixa01.valorAPagar();

    }
}
