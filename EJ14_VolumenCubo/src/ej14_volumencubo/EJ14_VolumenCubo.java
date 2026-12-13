/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej14_volumencubo;
import java.util.Scanner; 

public class EJ14_VolumenCubo {
    public static void main(String[] args) {
     
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingrese la medida del lado 1");
        int Lado1 = scanner.nextInt(); 
        
        System.out.println("Ingrese la medida del lado 2");
        int Lado2 = scanner.nextInt(); 
        
        System.out.println("Ingrese la medida del lado 3");
        int Lado3 = scanner.nextInt(); 
        
        int Volumen = Lado1 * Lado2 * Lado3; 
        
        System.out.println("El volumen del cubo es igual a: " + Volumen);
        
        scanner.close();
        
        
    }
    
}
