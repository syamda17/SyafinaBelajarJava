/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.syafinabelajarjava;

/**
 *
 * @author hp
 */
public class NestedLoop {
    public static void main(String[] args){
        int tinggi = 5;
        
        for (int i = 1; i <= tinggi; i++){
            for (int j = 1; j <= tinggi; j++){
                System.out.println("* ");
            }
            System.out.println();
        }
    }
    
}
