import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String PASSWORD = "ingenieria2025";
        int contador = 1;

        while (contador <= 3) {
            System.out.print("Contraseña: ");
            String intento = sc.nextLine();

            if (PASSWORD.equals(intento)) {
                System.out.println("Acceso concedido");
                return;
            } else {
                System.out.println("Incorrecta (intento " + contador + ")");
            }
            contador++;
        }

        System.out.println("Acceso denegado. Contacte soporte.");
    }
}
