package trabajo4;

import java.util.Scanner;

public class capicua {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("mete un numero:");
        int num = scanner.nextInt();
        String txt = "" + num;
        char[] letras = txt.toCharArray();
        boolean SiNo = true;

        for(int i=0;i<letras.length;i++){
            if(letras[i] != letras[letras.length-1-i]){
                SiNo = false;
                break;
            }
        }

        if(SiNo){
            System.out.println("si es capicua");
        }else{
            System.out.println("no es capicua");
        }

        scanner.close();
    }
}