/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;

/**
 *
 * @author hp
 */
public class Mahasiswa {
    public String nama;
    public String nim;
    public String ipk;
    
    public Mahasiswa(String nama, String nim, String ipk){
        this.nama = nama;
        this.nim = nim;
        this.ipk = ipk;
    }
    
    public void tampilInfo(){
        System.out.println("Nim  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("IPK  : " + ipk);
        System.out.println("--------------------");
    }
    public void belajar(){
        System.out.println(nama + " sedang belajar Java OOP.");
    }
}
