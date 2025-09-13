package Pertemuan4.konversi;

public class MainSuhu {
    public static void main(String[] args) {
        KonversiSuhu konversi = new KonversiSuhu();

        System.out.println("Konversi Celsius ke Fahrenheit (1-10):");
        for (int i = 1; i <= 10; i++) {
            double fahrenheit = konversi.toFahrenheit(i);
            System.out.println(i + "°C = " + fahrenheit + "°F");
        }
    }
}
