/* Construa a tabela de multiplicação de números de 1 a 10
(Ex.: 1 x 1 = 1, 1 x 2 = 2, etc.). */

public class Lista3_1 {
    public static void main(String[] args) {
        for(int i = 1; i < 11; i++){
            for(int j = 1; j < 11; j++){
                int x = i * j;
                System.out.printf(" %d x %d = %d \n", i, j, x);
            }
        }
    }
}
