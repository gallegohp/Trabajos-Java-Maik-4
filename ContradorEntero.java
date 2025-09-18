package trabajo4;

import java.util.Scanner;

public class ContradorEntero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el numero entero: ");
        String numero = scanner.nextLine();

        System.out.print("El numero tiene "+numero.length()+" Digitos");

        scanner.close();

    }
}
