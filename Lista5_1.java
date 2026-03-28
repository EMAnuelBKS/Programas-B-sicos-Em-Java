import java.util.*;

class Calculadora {
    int a, mem;
    public Calculadora(int a, int mem){
        this.a = a;
        this.mem = mem;
    }
    public int somar(){
        mem += a;
        return mem;
    }
    public int subitrair(){
        mem -=  a;
        return mem;
    }
    public int multplicar(){
        mem *= a;
        return mem;
    }
    public int dividir(){
        if(a != 0 ){
            mem /= a;
            return mem;
        }
        else{
            System.out.printf("Nao eh possivel dividir por zero \n");
            return mem;
        }
    }
    public int limpar(){
        return 0;
    }
    
}

public class Lista5_1 {
    public static void main(String[] args) {
        int mem = 0, op = 0, a;
        Scanner teclado = new Scanner(System.in);
        while(op != 6){
            System.out.printf("Estado da memória: %d\n" + //
                                "\n" + //
                                "Opções:\n" + //
                                "(1) Somar\n" + //
                                "(2) Subtrair\n" + //
                                "(3) Multiplicar\n" + //
                                "(4) Dividir\n" + //
                                "(5) Limpar memória\n" + //
                                "(6) Sair do programa\n", mem);
            op = teclado.nextInt();
            if(op > 0 && op <=4){
                System.out.printf("Digite o valor \n");
                a = teclado.nextInt();
                Calculadora calc = new Calculadora(a, mem);
                switch (op){
                    case 1: mem = calc.somar(); break;
                    case 2: mem = calc.subitrair(); break;
                    case 3: mem = calc.multplicar(); break;
                    case 4: mem = calc.dividir(); break;
                }
            } else if( op == 5){
                mem = 0;
            }
            
        }
        teclado.close();
    }
}
