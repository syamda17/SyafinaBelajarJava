/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;

/**
 *
 * @author hp
 */
public class RunLaptop {
    public static void main(String[] args) {

        // Buat 2 object laptop
        Laptop laptop1 = new Laptop("ASUS", 8000000, "Hitam");
        Laptop laptop2 = new Laptop("Lenovo", 10000000, "Abu-abu");

        // Tampilkan spek keduanya
        System.out.println("===== Spek Laptop 1 =====");
        laptop1.tampilSpek();

        System.out.println("===== Spek Laptop 2 =====");
        laptop2.tampilSpek();
        
        int hargaDiskon = laptop1.diskon(10);
        System.out.println("Harga Laptop 1 setelah diskon 10%: Rp" + hargaDiskon);
    }
}
