import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Valor inicial: ");
        int inicio = leer.nextInt();
        System.out.print("Valor final: ");
        int fin = leer.nextInt();

        if (inicio > fin) {
            System.out.println("Rango inválido.");
            return;
        }

        int total = 0;
        for (int n = inicio; n <= fin; n++) {
            total += n;
        }

        System.out.println("Suma total: " + total);
    }
}
