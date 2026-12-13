/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej6_perimetrorectangulo;
import java.util.Scanner; 

public class EJ6_PerimetroRectangulo {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese la base");
        double base = scanner.nextDouble(); 
        
        System.out.println("Ingrese la altura");
        double altura = scanner.nextDouble(); 
        
        Double perimetro = 2 * (base + altura); 
        
        System.out.println("El perimetro del rectangulo es: " + perimetro);
        
        scanner.close(); 
    }
    
}
