package trabajo4;
import java.util.Scanner;
public class SumaMatrices {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int [][] matriz = new int[3][3];
        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 3; columna++) {
                System.out.print("Elemento [" + fila + "][" + columna + "]: ");
                matriz[fila][columna] = scanner.nextInt();
            }
        }
        // no entiendo lo de la suma diagonales
        

        scanner.close();

    }
}
