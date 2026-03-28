import java.util.Scanner;

/* Faça um programa que leia a distância percorrida por um carro, o tempo gasto
e a quantidade de gasolina consumida. Em seguida, imprima a velocidade média (KM/h) e
o consumo de combustível (Km/l). */

public class Lista2_4 {
    public static void main(String[] args){
        Scanner teclado =  new Scanner(System.in);
        System.out.printf("Distância percorrida: \n");
        int distancia = teclado.nextInt();
        System.out.printf("Tempo gasto: \n");
        int tempo = teclado.nextInt();
        System.out.printf("Gasolina gasta: \n");
        int consumo = teclado.nextInt();

        int vm = distancia/tempo;
        int media = distancia/consumo;

        System.out.printf("Velocidade média: %d Km/h, Consumo: %d Km/l", vm, media);

        teclado.close();
    }
}
