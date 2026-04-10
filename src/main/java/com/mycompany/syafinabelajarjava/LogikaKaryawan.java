/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.syafinabelajarjava;
import java.util.Scanner;

/**
 *
 * @author hp
 */
public class LogikaKaryawan {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        int umur, pengalaman;
        
        System.out.print("Masukkan Umur: ");
        umur = scan.nextInt();
        
        System.out.print("Masukkan Pengalaman (tahun): ");
        pengalaman = scan.nextInt();
        
        boolean lolos = (umur>= 20) && (pengalaman >= 5);
        
        System.out.println("----------------");
        System.out.println("Status Kelulusan: " + lolos);
        
        boolean lolosAlternatif = (umur >= 30) || (pengalaman >= 5);
        System.out.println("Lolos Alternatif?" + lolosAlternatif);
        
        scan.close();
    }
}
