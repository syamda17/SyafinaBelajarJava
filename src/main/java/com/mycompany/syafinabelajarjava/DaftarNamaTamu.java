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
public class DaftarNamaTamu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah tamu: ");
        int jumlahTamu = scanner.nextInt();
        scanner.nextLine(); // bersihkan newline

        String[] namaTamu = new String[jumlahTamu];

        for (int i = 0; i < jumlahTamu; i++) {
            System.out.print("Masukkan nama tamu ke-" + (i + 1) + ": ");
            namaTamu[i] = scanner.nextLine();
        }

        System.out.println("\n=== Daftar Nama Tamu ===");
        for (int i = 0; i < namaTamu.length; i++) {
            System.out.println("Tamu " + (i + 1) + ": " + namaTamu[i]);
        }

        int hitungA = 0;
        for (int i = 0; i < namaTamu.length; i++) {
            if (namaTamu[i].startsWith("A") || namaTamu[i].startsWith("a")) {
                hitungA++;
            }
        }

        System.out.println("\nJumlah tamu yang namanya diawali 'A': " + hitungA);

        scanner.close();
    }
}
