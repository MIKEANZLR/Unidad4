public class ejercicio7 {
    public static void main(String[] args) {

        char[] datos = {'e','x','a','m','u','i','d','o','t','u'};
        int vocales = 0;

        for (int j = 0; j < datos.length; j++) {
            char c = datos[j];
            switch (c) {
                case 'a': case 'e': case 'i': case 'o': case 'u':
                    vocales++;
                    break;
            }
        }

        System.out.println("Vocales encontradas: " + vocales);
    }
}
