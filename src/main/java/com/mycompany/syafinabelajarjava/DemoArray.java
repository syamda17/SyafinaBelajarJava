/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;

/**
 *
 * @author hp
 */
public class DemoArray {
    public static void main(String[] args){
        String[] namaBuah = {"Apel", "Jeruk", "Mangga"};
        
        System.out.println("Buah Pertama : " + namaBuah[0]); //Apel
        System.out.println("Buah kedua   : " + namaBuah[1]); //jeruk
        System.out.println("Buah Ketiga  : " + namaBuah[2]); //mangga
        
        namaBuah[1] = "Nanas";
        System.out.println("Buah Kedua (Setelah diubah): " + namaBuah[1]);
        
        System.out.println("Jumlah Buah : " + namaBuah.length);
    }
}
