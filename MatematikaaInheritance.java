package matematikaa;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class MatematikaaInheritance {

    public static void main(String[] args) {
        Matematika2 mtk = new Matematika2();

        System.out.println("Tambah: " + mtk.tambah (10, 5));
        System.out.println("Kurang: " + mtk.kurang(10, 5));
        System.out.println("Kali: " + mtk.kali(10, 5));
        System.out.println("Bagi: " + mtk.bagi(10, 5));
        System.out.println("Modulus: " + mtk.modulus(10, 5));
    }
}


