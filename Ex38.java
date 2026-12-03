package exerciciosFacu.faccat;

import java.util.Scanner;

/*
Exercícios 27 ao 38 utilizar Seleção Aninhada ou Concatenada (ver capítulos 8.1 e 8.2)

38) Faça um algoritmo para ler um número que é um código de usuário. Caso este código seja
diferente de um código armazenado internamente no algoritmo (igual a 1234) deve ser apresentada a
mensagem ‘Usuário inválido!’. Caso o Código seja correto, deve ser lido outro valor que é a senha. Se
esta senha estiver incorreta (a certa é 9999) deve ser mostrada a mensagem ‘senha incorreta’. Caso a
senha esteja correta, deve ser mostrada a mensagem ‘Acesso permitido’.
*/
public class Ex38 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o código de usuário: ");
        int codigoUsuario = entrada.nextInt();

        if(codigoUsuario != 1234){
            System.out.println("Usuário inválido!");
        }else{
            System.out.println("Informe a senha: ");
            int senha = entrada.nextInt();
            if(senha != 9999){
                System.out.println("senha incorreta");
            }else{
                System.out.println("Acesso permitido");
            }
        }
    }
}
