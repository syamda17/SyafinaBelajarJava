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
public class KasirSederhana {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int total = 0;      // Variabel untuk menyimpan total harga
        char lanjut;        // Variabel untuk menyimpan jawaban y/n
        
        System.out.println("===== KASIR SEDERHANA =====");
        
        // Menggunakan do-while agar minimal 1 kali masuk ke dalam loop
        do {
            System.out.print("Masukkan harga barang: Rp ");
            int harga = input.nextInt();
            total = total + harga;  // Tambahkan harga ke total
            
            System.out.print("Ada barang lagi? (y/n): ");
            lanjut = input.next().charAt(0);  // Ambil karakter pertama (y atau n)
            
        } while (lanjut == 'y' || lanjut == 'Y');  // Ulangi jika jawaban 'y'
        
        // Tampilkan total setelah loop selesai
        System.out.println("===========================");
        System.out.println("Total Harga: Rp " + total);
        System.out.println("===========================");
        input.close();
    }
    
}
