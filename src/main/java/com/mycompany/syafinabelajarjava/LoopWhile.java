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
public class LoopWhile {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int angkaRahasia = 17;
        int tebakan = 0;
        while (tebakan != angkaRahasia){
            System.out.print("Tebak Angka (10-20}: ");
            tebakan = scan.nextInt();
            if (tebakan != angkaRahasia){
                System.out.println("Salah! Coba Lagi Dong");
            }
        }
        
        System.out.println("Benar anjay wkwkw Angka Rahasianya itu " + angkaRahasia);
        scan.close();
    }
    
}
