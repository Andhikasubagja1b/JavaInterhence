package konversisuhu;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class DemoKonveersiSuhu {
        public class DemoKonversiSuhu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KonversiSuhu2 suhu = new KonversiSuhu2();

        System.out.print("Masukkan suhu dalam Celcius: ");
        double c = input.nextDouble();

        System.out.print("Masukkan suhu dalam Fahrenheit: ");
        double f = input.nextDouble();

        System.out.print("Masukkan suhu dalam Reamur: ");
        double r = input.nextDouble();

        System.out.println("\n=== HASIL KONVERSI ===");
        System.out.println("Celcius ke Fahrenheit : " + suhu.celciusToFahrenheit(c));
        System.out.println("Celcius ke Reamur     : " + suhu.celciusToReamur(c));
        System.out.println("Fahrenheit ke Reamur  : " + suhu.fahrenheitToReamur(f));
        System.out.println("Reamur ke Celcius     : " + suhu.reamurToCelcius(r));
        System.out.println("Reamur ke Fahrenheit  : " + suhu.reamurToFahrenheit(r));
    }
}
        
}