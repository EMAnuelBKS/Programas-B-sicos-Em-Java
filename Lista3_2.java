import java.util.Scanner;

/* Calcule a série de Fibonacci para um número inteiro não negativo informado
pelo usuário. A série de Fibonacci inicia com os números F0 = 0 e F1 = 1, e cada número
posterior equivale à soma dos dois números anteriores (Fn = Fn-1 + Fn-2). Por exemplo,
caso o usuário informe o número 9, o resultado seria: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34. */


public class Lista3_2 {
    public static void main(String[] args){
            Scanner teclado = new Scanner(System.in);

            System.out.printf("Qual o numero desejado na sequencia? \n");
            int n = teclado.nextInt();
            teclado.close();

            int a = 1, b = 1;
            System.out.printf("imprimindo squencia... \n");
            for(int i = 0; i <= n; i++){
                if(i < 3){
                    if(i == 0){
                        System.out.printf("%d ", 0);
                    } 
                    if(i == 1){
                        System.out.printf("%d ", 1);    
                    }
                    if(i == 2){
                        System.out.printf("%d ", 1);
                    }
                }
                 else {
                    int x =  a + b;
                    a = b;
                    b = x;
                    System.out.printf("%d ", x);
                }
            }
    }
}
