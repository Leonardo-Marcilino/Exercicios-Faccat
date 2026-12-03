package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 3 ao 11 utilizar Operadores Aritméticos (ver capítulo 5)

6) Escreva um algoritmo para ler as dimensões de um retângulo (base e altura), calcular e escrever a
área do retângulo.

O QUE APRENDI NESTE EXERCÍCIO:

1 - Métodos de cálculo do próprio objeto: Quando um metodo precisa calcular algo usando atributos da própria classe (como área = base * altura), ele não precisa receber parâmetros. Ele usa direto o estado do objeto (this.base \* this.altura).
2 - Cuidado com os operadores relacionais nas validações: Testar se a entrada é inválida exige atenção ao operador (usar &lt;= 0 para rejeitar nulos/negativos, e não &gt; 0).

*/

public class Ex6 {
    public static class Retangulo{
        private float base;
        private float altura;

        public void setBase(float novoValorBase){
            if(novoValorBase <= 0){
                throw new IllegalArgumentException("O valor não pode ser negativo: " + novoValorBase);
            }
            this.base = novoValorBase;
        }
        public void setAltura(float novoValorAltura){
            if(novoValorAltura <= 0){
                throw new IllegalArgumentException("O valor não pode ser negativo: " + novoValorAltura);
            }
            this.altura = novoValorAltura;
        }
        public float getBase() {
            return base;
        }
        public float getAltura() {
            return altura;
        }

        public float getAreaRetangulo(){
            return this.base * this.altura;
        }
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Retangulo retangulo01 = new Retangulo();
        boolean valorValido = false;

        while(!valorValido){
            try{
                System.out.println("Informe o valor da base: ");

                retangulo01.setBase(entrada.nextFloat());

                valorValido = true;
            }catch (IllegalArgumentException e){
                System.out.println("Ops! " + e.getMessage() + ". Tente novamente.\n");
            }
        }

        valorValido = false;

        while(!valorValido){
            try{
                System.out.println("Informe o valor da altura: ");

                retangulo01.setAltura(entrada.nextFloat());

                valorValido = true;
            }catch (IllegalArgumentException e){
                System.out.println("Ops! " + e.getMessage() + ". Tente novamente.\n");
            }
        }
        System.out.println("A base é: " + retangulo01.getBase() + "\nA altura é: " + retangulo01.getAltura() + "\nA area é: " + retangulo01.getAreaRetangulo());

    }
}
