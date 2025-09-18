package trabajo4;
import java.util.Scanner;
public class AnalizarTextos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un texto: ");
        String texto = scanner.nextLine();

        int letras = 0;
        int espacios = 0;

        for (int i = 0; i < texto.length(); i++){
            char c = texto.charAt(i);
            if (Character.isLetter(c)){
                letras++;
            } else if (c == ' '){
                espacios++;
            }
        }
        String[] palabras = texto.split("\\s+"); // evita contar espacios extra
        int cantidadPalabras = palabras.length;

        System.out.println("Palabras: " + cantidadPalabras);
        System.out.println("Letras: " + letras);
        System.out.println("Espacios: " + espacios);


        scanner.close();
    }
}
