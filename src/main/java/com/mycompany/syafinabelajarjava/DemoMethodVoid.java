/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;

/**
 *
 * @author hp
 */
public class DemoMethodVoid {
    //1. Method untuk mencetak garis pembatas
    static void garis(){
        System.out.println("=======================");
    }
    //2. Method dengan parameter (menerima input)
    static void sapaTeman(String nama) {
        System.out.println("Halo, " + nama +"! Selamat di java.");
    }
    
    public static void main(String[] args){
        // Memanggil method
        garis(); // jalankan method garis 
        sapaTeman("Budi"); // kirim "Budi" ke method sapaTeman
        sapaTeman("Siti");
        garis();
    }
}
