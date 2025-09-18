/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matematikaa;

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class Matematikaa {
    public int tambah(int a, int b) {
        return a + b;
    }

    public int kurang(int a, int b) {
        return a - b;
    }

    public int kali(int a, int b) {
        return a * b;
    }

    public int bagi(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Pembagi nol!");
            return 0;
        }
        return a / b;
    }
}
