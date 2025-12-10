import java.util.Scanner;

public class ejercicio9 {

    public static void mostrar(int limite) {
        for (int x = 1; x <= limite; x++) {
            if (x % 2 == 0) {
                System.out.println("Par");
            } else {
                System.out.println("Impar");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa límite: ");
        int n = sc.nextInt();

        mostrar(n);
    }
}
