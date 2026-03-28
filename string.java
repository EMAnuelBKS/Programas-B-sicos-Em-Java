import java.util.Scanner;

/* Crie um programa que leia uma String e conte o número de vogais (a, e, i, o, u). */

public class string {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.printf("\nDigite a palavra a ser lida: ");
        String palavra = teclado.nextLine().trim();
        int cont = 0;
        teclado.close();
        for(int i = 0; i < palavra.length(); i++){
            char letra = Character.toLowerCase(palavra.charAt(i));
            if(letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){
                cont++;
            }
        }
        System.out.printf("A palvra: %s tem: %d vogais \n", palavra, cont);
        

    }
}
