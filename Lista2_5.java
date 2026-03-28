import java.util.Scanner;
/* Faça um programa que leia três coordenadas num espaço 2D e indique se
formam um triângulo, juntamente com o seu tipo (equilátero, isósceles e escaleno)
○ Equilátero: todos os lados iguais
○ Isósceles: dois lados iguais
○ Escaleno: todos os lados diferentes */

public class Lista2_5 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        
        System.out.printf("Digite as coordenadas de A(x,y): \n");
        Double ax = teclado.nextDouble();
        Double ay = teclado.nextDouble();
        System.out.printf("Digite as coordenadas de B(x,y): \n");
        Double bx = teclado.nextDouble();
        Double by = teclado.nextDouble();
        System.out.printf("Digite as coordenadas de C(x,y): \n");
        Double cx = teclado.nextDouble();
        Double cy = teclado.nextDouble();

        Double AB = Math.sqrt(Math.pow(ax - bx, 2) + Math.pow(ay - by, 2));
        Double AC = Math.sqrt(Math.pow(ax - cx, 2) + Math.pow(ay - cy, 2));
        Double BC = Math.sqrt(Math.pow(bx - cx, 2) + Math.pow(by - cy, 2));

        teclado.close();
        
        if((Math.abs(AC - BC) < AB && AB < (AC + BC)) && (Math.abs(AB - BC) < AC && AC < (AB + BC)) && (Math.abs(AB - AC) < BC && BC < (AB + AC))){
            if (AB == AC && AC == BC) {
                System.out.println("Equilátero: todos os lados iguais.");
            } else if (AB == AC || AB == BC || AC == BC) {
                System.out.println("Isósceles: dois lados iguais.");
            } else {
                System.out.println("Escaleno: todos os lados diferentes.");
            }
        }else{
            System.out.println("Os pontos NÃO formam um triângulo.");
        }
    }
}