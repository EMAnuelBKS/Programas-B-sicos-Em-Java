import java.util.Scanner;

/* Crie um programa para ler inicialmente o número de alunos de uma turma. Em
seguida, leia as notas dos alunos dessa turma. Ao final, imprima a média da turma e as
notas acima da média.
 */
public class Lista4_1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.printf("Quantas notas serao dadas: ");
        int n = teclado.nextInt();
        double[] notas = new double[n];
        double soma = 0;
        int acimaDaMedia = 0;
        int[] parabens;

        for(int i = 0; i < n; i++){
            System.out.printf("De a nota %d\n", 1+i);
            notas[i] = teclado.nextDouble();
            soma += notas[i];
        }
        teclado.close();
        double media = soma/n;

        for(int i = 0; i < n; i++){
            if(notas[i] > media){
                acimaDaMedia += 1;
            }
        }
        parabens = new int[acimaDaMedia];
        for(int j = 0; j < n; j++){
            if(notas[j] > media){
                parabens[j] = 1 + j;
            }
        }
        System.out.printf("A media da turma eh: %.2f\n", media);

        for(int i = 0; i < parabens.length; i++){
            System.out.printf("Parabens ao aluno %d\n", parabens[i]);
        }
    }
}