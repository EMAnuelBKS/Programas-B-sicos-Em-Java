import java.util.Scanner;

/* Faça um programa que para cada produto informado (nome, preço e
quantidade), escreva o nome do produto comprado e o valor total a ser pago, considerando
que são oferecidos descontos pelo número de unidades compradas, segundo as opções
abaixo:
a. Até 10 unidades: valor total
b. de 11 a 20 unidades: 10% de desconto
c. de 21 a 50 unidades: 20% de desconto
d. acima de 50 unidades: 25% de desconto */

public class Lista2_6 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.printf("Digite o nome do produto: \n");
        String produto = teclado.nextLine();
        System.out.print("Digite o preço do produto: \n");
        Double preco = teclado.nextDouble();
        System.out.printf("Digite  a qntd de produto a serem comprados: \n");
        int qntd = teclado.nextInt();

        teclado.close();
        if ((qntd < 11)) {
            System.out.printf("Voce pagara %.2f pelos %s", qntd * preco, produto);
        } else {
            if( qntd < 21){
                System.out.printf("Voce pagara %.2f pelos %s", (qntd * preco) * 0.9, produto);
            } else {
                if(qntd < 51){
                    System.out.printf("Voce pagara %.2f pelos %s", qntd * preco * 0.8, produto);
                }
            }
        } if(qntd > 50){
            System.out.printf("Voce pagara %.2f pelos %s", qntd * preco * 0.75, produto);
        }
    }   
}