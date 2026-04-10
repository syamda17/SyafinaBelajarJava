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
public class InputArray {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Berapa banyak data yang mau disimpan? ");
        int jumlah = scan.nextInt();
        
        int[] data = new int[jumlah];
        for (int i = 0; i < jumlah; i++){
            System.out.print("Masukkan data ke-" + (i + i)+ ":");
            data[i] = scan.nextInt();
        }
        
        System.out.println("\\n--- Data yang Tersimpan ---");
        for (int i = 0; i < jumlah; i++){
            System.out.println("Data["+ 1 +"] = " + data[1]);
        }
        
        scan.close();
    }
}
