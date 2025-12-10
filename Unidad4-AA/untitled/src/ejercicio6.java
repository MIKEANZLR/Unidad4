public class ejercicio6 {
    public static void main(String[] args) {
        int[] lista = {4, 9, 13, 22, 31};

        System.out.println("Elementos en orden inverso:");
        for (int i = lista.length - 1; i >= 0; i--) {
            System.out.println(lista[i]);
        }
    }
}
