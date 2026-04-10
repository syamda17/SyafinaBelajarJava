/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;

/**
 *
 * @author hp
 */
public class DemoMethodReturn {
    // method menghitung luas persegi panjang
    // Menerima 2 paramenter (p dan l), mengembalikan angka (int)
    static int hitungLuas(int panjang, int lebar){
        int hasil = panjang * lebar;
        return hasil; // kirim nilai hasil kembali
    }
    
    //Method mengecek bilangan genap 
    // Mengembalikan boolean (true/false)
    static boolean isGenap(int angka){
        if (angka % 2 == 0){
            return true;
        }else {
            return false;
        }
        // atau bisa singkat: return (angka % 2 == 0);
    }
    public static void main(String[] args){
        //1. Menggunakan method hitungLuas
        int luas = hitungLuas(10, 5); // Tangkap hasil ke variabel
        System.out.println("Luas Lain: " + hitungLuas(7, 3));
        
        //2. Menggunakan method isGenap
        int nilai = 10;
        if (isGenap(nilai)){
            System.out.println(nilai + " adalah Genap");
        }else{
            System.out.println(nilai + " adalah Ganjil");
        }
    }
}
