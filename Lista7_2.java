//import java.util.*;

/*Exercício: Faça uma classe Animal com um método abstrato “fala”.
- Faça as classes Homem, Cão e Gato, herdando de animal, redefinindo o método “fala”
para retornar “Oi”, “Au au” e “Miau”, respectivamente.
- Crie um vetor de 10 Animais e instancie aleatoriamente Homens, Cães e Gatos nesse
vetor.
- Faça um loop por todos os animais do vetor, pedindo para eles falarem. */

abstract class Animal{
    protected String nome;
    public abstract void emitirSom();
    public Animal(String nome){
        this.nome = nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
}

class Homem extends Animal{
    public Homem(String nome){
        super(nome);
    }

    @Override
    public void emitirSom(){
        System.out.printf(" O %s falou\n", nome);
    }
}

class Cao extends Animal{
    public Cao(String nome){
        super(nome);
    }
    @Override
    public void emitirSom(){
        System.out.printf(" O %s Latiu\n", nome);
    }
}

class Gato extends Animal{
    public Gato(String nome){
        super(nome);
    }
    @Override
    public void emitirSom(){
        System.out.printf("%s Miou\n", nome);
    }
}
/* 
public class Lista7_2 {
    public static void main(String[] args){
        //Scanner teclado = new Scanner(System.in);
        Random random =  new Random();
        Animal anmais[] = new Animal[10];

        for(int i = 0; i < animais.length; i++){

        }
    }
}*/