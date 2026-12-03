package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 3 ao 11 utilizar Operadores Aritméticos (ver capítulo 5)

5) Escreva um algoritmo para ler um valor (do teclado) e escrever (na tela) o seu antecessor.

O QUE APRENDI NESTE EXERCÍCIO:

1 - Validação de entrada de dados, trabalhando com o Setter e validação;
- Se declararmos um atributo solto dentro de uma classe "int valor" qualquer outro programa consegue alterar
e deixar esse valor como bem entende (fazendo objeto.valor = -999) fazendo o valor ficar negativo deixando o sistema
inconsistente.

- Para evitar essa ocorrencia tormamos o elemento private (só a própria classe enxerga e altera),
criamos o metodo **setValor** **público**, que recebe a nova entrada,
**testa se ela é válida** e só atualiza a variável se passar na regra

-- **throw new IllegalArgumentException(...)
Ele lança um erro e interrompe o metodo se a regra for violada, impedindo que o
objeto guarde um dado inválido.

- Sempre que criarmos uma classe dentro de outra precismos deixar ela public static, porque quando você coloca uma classe dentro de outra sem a palavra `static` (`public static class Valores`), o Java entende que ela é uma *Inner Class* (classe interna de instância). Isso significa que o `main` não consegue dar `new Valores()`

* **Encapsulamento:** Protegeu o atributo com `private` e garantiu a consistência no `setValor`.
* **Lançamento e captura de exceções:** O `set` rejeita o dado com `throw` e o `main` trata a tentativa no `try-catch` dentro do laço `while`.
* **Separação de responsabilidades:** A classe `Valores` não sabe nada sobre teclado/terminal (ficou pura), enquanto o `main` gerencia o fluxo com o usuário.

*/
public class Ex5 {
    public static class Valores {
        // Atributo privado (protegido contra acesso direto externo)
        private int valor;

        // Setter com validação
        public void setValor(int novoValor) {
            if (novoValor < 0) {
                throw new IllegalArgumentException("O valor não pode ser negativo: " + novoValor);
            }
            this.valor = novoValor;
        }

        // Getter para permitir a leitura do valor de forma controlada
        public int getValor() {
            return this.valor;
        }

        public int getValorAntecessor() {
            return this.valor - 1;
        }
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Valores valor01 = new Valores();
        boolean valorValido = false;

        while (!valorValido) {
            try {
                System.out.println("Informe um valor positivo e descubra o seu antecessor");

                valor01.setValor(entrada.nextInt());

                valorValido = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Ops! " + e.getMessage() + ". Tente novamente.\n");
            }
        }
        System.out.println("O valor informado foi " + valor01.getValor() + " e o seu antecessor é " + valor01.getValorAntecessor());
    }
}
