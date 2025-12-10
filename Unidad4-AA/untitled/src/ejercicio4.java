import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Número a convertir: ");
        double num = sc.nextDouble();

        System.out.println("1) Km → Millas");
        System.out.println("2) °C → °F");
        System.out.println("3) m → ft");
        System.out.print("Opción: ");
        int opc = sc.nextInt();

        double conv;

        switch (opc) {
            case 1:
                conv = num * 0.621371;
                break;
            case 2:
                conv = (num * 9.0/5.0) + 32;
                break;
            case 3:
                conv = num * 3.28084;
                break;
            default:
                System.out.println("Opción no válida");
                return;
        }

        System.out.println("Resultado: " + conv);
    }
}
