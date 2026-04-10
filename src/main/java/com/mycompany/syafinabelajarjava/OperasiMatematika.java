/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;

/**
 *
 * @author hp
 */
public class OperasiMatematika {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        
        System.out.println("nilai a = " + a);
        System.out.println("nilai b = " + b);
        System.out.println("--------------");
        
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
        
        double hasilBagi = (double) a / b;
        System.out.println("a / b (desimal) = " + hasilBagi);
        
    }
}
