import java.util.*;
/* Exercício: crie uma classe Data para representar uma data. Para criar uma data é obrigatório
informar dia, mês e ano. Crie, também, três métodos:
1. dataValida() que deverá retornar true se os valores de dia, mês e ano
formarem uma data válida ou false caso contrário.
2. anoBissexto() que deverá retornar true se os valores de dia, mês e ano
formarem uma data válida e o ano for bissexto ou false caso contrário.
3. imprime() que deverá imprimir a data com o separador default "/" ou com um
separador definido pelo usuário. Caso a data seja inválida, o método deverá
imprimir "INVÁLIDA". */

class Data{
    int d;
    int m;
    int a;

    public Data(int d, int m, int a){
        this.d = d;
        this.m = m;
        this.a = a;
    }
    public boolean dataValida(){
        if (a < 1 || m < 1 || m > 12 || d < 1) return false;
        int[] diasPorMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if(anoBissexto()) diasPorMes[1] = 29;
        if(d > diasPorMes[m - 1]) return false;
        return true;
    }
    public boolean anoBissexto(){
        if(a < 1 || m < 1 || m > 12 || d < 1) return false;
        if((a % 4 == 0 && a % 100 != 0) || (a % 400 == 0)) return true;
        else return false; 
    }
    public void imprime(){
        imprime_("/");
    }
    public void imprime_(String sep){
        if(dataValida()){
            System.out.printf("%d %s %d %s %d", d, sep, m, sep, a);
        }
    }    
}


public class Lista6_6{
    public static void main(String[] args){
        System.out.print("Informe o dia: ");
        Scanner teclado = new Scanner(System.in);
        int dia = teclado.nextInt();

        System.out.print("Informe o mês: ");
        int mes = teclado.nextInt();

        System.out.print("Informe o ano: ");
        int ano = teclado.nextInt();
        
        Data teste = new Data(dia, mes, ano);

        System.out.print("Deseja informar separador? 0/1");
        int resp = teclado.nextInt();

        if(resp != 0){
            System.out.print("informe o separador: ");
            String sep = teclado.next();
            teste.imprime_(sep);
        }else{
            teste.imprime();
        }
        teclado.close();
    }
}