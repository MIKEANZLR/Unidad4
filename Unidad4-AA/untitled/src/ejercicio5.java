import java.util.Scanner;

public class ejercicio5 {

    public static String tipo(int x) {
        if (x >= 90 && x <= 100) return "Sobresaliente";
        if (x >= 80) return "Notable";
        if (x >= 70) return "Aprobatorio";
        return "Reprobatorio";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Calificación: ");
        int nota = sc.nextInt();

        System.out.println("Nivel: " + tipo(nota));
    }
}
