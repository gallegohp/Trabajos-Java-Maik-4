package trabajo4;

import java.util.Scanner;

public class PiramideAsteriscos {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el numero: ");
        int numero = scanner.nextInt();
        StringBuilder asteriscos = new StringBuilder("*");
        for (int i = 0; i<numero ; i++){    
            System.out.println(asteriscos);
            asteriscos.append("*");
        }

        scanner.close();

    }
}
