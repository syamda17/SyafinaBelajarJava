/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;

/**
 *
 * @author hp
 */
public class RunKalkulatorOOP {
    public static void main(String[] args){
        KalkulatorOOP klak = new KalkulatorOOP();
        
        int hasil = klak.tambah(10, 5);
        System.out.println("Hasil Tambah: " + hasil);
        System.out.println("Hasil Kurang: " + klak.kurang(10, 5));
    }
}
