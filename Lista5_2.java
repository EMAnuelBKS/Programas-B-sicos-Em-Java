import java.util.*;

/* Faça um método que calcule a média de um aluno de acordo com o critério
definido neste curso. Além disso, faça um outro método que informe o status do
aluno de acordo com as regras seguir:
● Nota acima de 6 à “Aprovado”
● Nota entre 4 e 6 à Conceito “Verificação Suplementar”
● Nota abaixo de 4 à Conceito “Reprovado” */
class Nota{
    float ponto;

    public Nota(float ponto){
        this.ponto = ponto;
    }
    public float media(){
        return ponto /= 2;
    }
}

class Aprovacao{
    float nota;
    public Aprovacao(float nota){
        this.nota = nota;
    }
    public void resultado(){
        if(nota > 5.95) System.out.printf(" Aprovado \n");
        if(nota < 5.95 && nota > 4) System.out.printf(" VS\n");
        if(nota < 4) System.out.printf("REPROVED\n");
    }
}

public class Lista5_2 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.printf("Digite a soma das notas: \n");
        float a =  teclado.nextFloat();
        Nota rs = new Nota(a);
        float media = rs.media();
        Aprovacao ap = new Aprovacao(media);
        ap.resultado();
        teclado.close();
        
    }
}
