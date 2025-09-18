package trabajo4;

import java.util.Random;

public class contraseña {
    public static void main(String[] args) {
        
        String letras = "abcdeFGHIJK1234567890@#$%&";
        String contraseña = "";
        Random ramdom = new Random();

        for(int i=0;i<8;i++){
            int num = ramdom.nextInt(letras.length());
            contraseña = contraseña + letras.charAt(num);
        }

        System.out.println("tu contrasena es: " +contraseña);
    }
}