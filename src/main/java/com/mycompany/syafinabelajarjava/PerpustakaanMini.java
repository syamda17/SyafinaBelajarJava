/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;
import java.util.Scanner;
/**
 *
 * @author hp
 */
public class PerpustakaanMini {
    static String[] daftarBuku = {
        "Wanita Tangguh",
        "laskar pelangi",
        "Ayah, ini arahnya kemana",
        "Atomic Habits ",
        "Perahu kertas"
    };
    
    static void tampilanDaftarBuku(){
        System.out.println("=====================");
        System.out.println("  PERPUSTAKAAN MINI  ");
        System.out.println("=====================");
        System.out.println("Daftar Buku yang Tersedia");
        for (int i = 0; i < daftarBuku.length; i++){
            System.out.println((i + 1) + ". " + daftarBuku[i]);
        }
        System.out.println("=====================");
    }
    static boolean cariBuku(String judul){
        for (String buku : daftarBuku){
            if (buku.equalsIgnoreCase(judul)){
                return true; //Kalau Buku Ditemukan
            }
        }
        return false;// Kalau buku tidak ditemukan
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        tampilanDaftarBuku();
        
        System.out.print("\nMasukkan judul buku yang dicari: ");
        String cariBuku = scanner.nextLine();
        boolean ketemu = cariBuku(cariBuku);

        if (ketemu) {
            System.out.println("✓ Buku tersedia!");
        } else {
            System.out.println("✗ Buku tidak ditemukan.");
        }

        scanner.close();
    }
}