import java.util.*;
/*Crie um programa que leia números inteiros positivos e imprima o somatório desses

números. O programa deve parar de ler quando o usuários digitar um número menor ou igual a

zero. Faça o tratamento de exceção para o caso do usuário não digitar um número quando

solicitado. */
public class Lista8_1 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        int soma = 0;
        while(true){
            try{
                System.out.println("Digite um numero postivo");
                int num  = teclado.nextInt();
                if(num < 0) {break;}
                soma += num;
                System.out.printf("Somatório atual: %d\n", soma);
            }catch (InputMismatchException e){
                teclado.nextLine();
            }
        }
        teclado.close();
    }
}
