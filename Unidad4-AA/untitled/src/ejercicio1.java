import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Elige la figura:");
        System.out.println("1. Círculo");
        System.out.println("2. Rectángulo");
        int opcion = in.nextInt();

        double resultado;

        if (opcion == 1) {
            System.out.print("Radio: ");
            double r = in.nextDouble();
            resultado = Math.PI * (r * r);
        } else if (opcion == 2) {
            System.out.print("Base: ");
            double base = in.nextDouble();
            System.out.print("Altura: ");
            double altura = in.nextDouble();
            resultado = base * altura;
        } else {
            System.out.println("Opción inválida");
            return;
        }

        System.out.println("Área = " + resultado);

        String msg = (resultado > 100) ? "Mayor a 100" : "Menor o igual a 100";
        System.out.println(msg);
    }
}
