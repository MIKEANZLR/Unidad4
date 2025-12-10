import java.util.Scanner;

public class ejercicio10 {

    public static float promedio(float[] v) {
        float acum = 0;
        for (int k = 0; k < v.length; k++) {
            acum += v[k];
        }
        return acum / v.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float[] notas = new float[5];

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Calificación " + (i+1) + ": ");
            notas[i] = sc.nextFloat();
        }

        float pro = promedio(notas);
        System.out.println("Promedio final: " + pro);
    }
}
