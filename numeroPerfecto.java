package trabajo4;
import java.util.Scanner;

public class numeroPerfecto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Escriba el número: ");
        int numero = scanner.nextInt();

        int suma = 0;
        StringBuilder cadenaNumeros = new StringBuilder();

        for (int i = 1; i < numero; i++) {
            if (numero % i == 0) {
                suma += i;
                cadenaNumeros.append(" +").append(i);
            }
        }

        System.out.println("Divisores propios:" + cadenaNumeros);
        System.out.println("Suma de divisores: " + suma);

        if (suma == numero) {
            System.out.println("Es un número perfecto");
        } else {
            System.out.println("No es un número perfecto");
        }

        scanner.close();
    }
}