package trabajo4;

import java.util.Scanner;

public class Binario {
    public static void main(String[] args) {
        //Maik la verdad se paso con este ejercicio xd (mi cabezaaaaaaaaaaaaaaaaaaaa)

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el numero");
        int numero = scanner.nextInt();
        
        StringBuilder numeroBinario = new StringBuilder("");

        if (numero == 0) {
            numeroBinario.append("0");
        } else {
            while (numero > 0) {
                int residuo = numero % 2;
                numeroBinario.insert(0, residuo);
                numero = numero / 2;
            }
        }

        System.out.print(numeroBinario);

        scanner.close();
    }
}
