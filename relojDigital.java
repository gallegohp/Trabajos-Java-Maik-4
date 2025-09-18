package trabajo4;

public class relojDigital {
    public static void main(String[] args) {
        for (int horas = 0; horas < 24; horas++) {
            for (int minutos = 0; minutos < 60; minutos++) {
                for (int segundos = 0; segundos < 60; segundos++) {
                    String h = String.format("%02d", horas);
                    String m = String.format("%02d", minutos);
                    String s = String.format("%02d", segundos);
                    System.out.println(h + ":" + m + ":" + s);
                }
            }
        }
    }
}