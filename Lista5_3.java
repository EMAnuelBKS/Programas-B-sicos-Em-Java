import java.util.*;

class Tempo {
    int segundos;

    public Tempo(int segundos) {
        this.segundos = segundos;
    }

    public int horas() {
        return segundos / 3600;
    }

    public int minutos() {
        return (segundos % 3600) / 60;
    }

    public int segundosRestantes() {
        return segundos % 60;
    }
}

public class Lista5_3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite os segundos: ");
        int segundos = teclado.nextInt();
        teclado.close();

        Tempo aux = new Tempo(segundos);

        System.out.printf("Horas: %d\n", aux.horas());
        System.out.printf("Minutos: %d\n", aux.minutos());
        System.out.printf("Segundos: %d\n", aux.segundosRestantes());
    }
}
