import java.util.Scanner;
/*Leia uma variável t com um tempo qualquer em segundos e imprima esse
valor em hora, minuto e segundo. */
public class Lista2_3 {
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);
        System.out.printf("Digite os segundos: \n");
        int t = teclado.nextInt();
        int horas =  (t / 3600);
        int min = (int)(t % 3600) / 60;
        int segundos = t - ( horas * 3600 + min * 60);
        System.out.printf("H: %d M: %d S: %d", horas, min, segundos);


        teclado.close();
    }
}
