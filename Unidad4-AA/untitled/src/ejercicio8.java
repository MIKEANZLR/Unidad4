import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arreglo = {2, 7, 14, 18, 25, 33, 40};

        System.out.print("Número a buscar: ");
        int buscar = sc.nextInt();

        int pos = 0;
        boolean existe = false;

        while (pos < arreglo.length) {
            if (arreglo[pos] == buscar) {
                existe = true;
                break;
            }
            pos++;
        }

        if (existe) {
            System.out.println("Encontrado en el índice: " + pos);
        } else {
            System.out.println("No está en el arreglo.");
        }
    }
}
