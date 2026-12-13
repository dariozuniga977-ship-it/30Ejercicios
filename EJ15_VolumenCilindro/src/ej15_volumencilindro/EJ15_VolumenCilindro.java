/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej15_volumencilindro;
import java.util.Scanner; 

public class EJ15_VolumenCilindro {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        double PI = 3.1416; 
        
        System.out.println("Ingrese el radio");
        double radio = scanner.nextInt(); 
        
        System.out.println("Ingrese la altura");
        double altura = scanner.nextInt(); 
        
        double Volumen = (PI * radio * radio * altura); 
        
        System.out.println("El volumen del cilindro es igual a: " + Volumen);
        
        scanner.close();
        
      
    }
    
}
