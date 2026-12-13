/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej9_metrosacentimetros;
import java.util.Scanner;

public class EJ9_MetrosACentimetros {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite metros");
        int metros = scanner.nextInt(); 
        
        int Centimetros = metros * 100; 
        
        System.out.println("La conversión a centimetros es: " + Centimetros);
        
        scanner.close();
        
     
    }
    
}
