/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej4_areaciruculo;
import java.util.Scanner; 

public class EJ4_AreaCiruculo {
    public static void main(String[] args) {
        final Double PI = 3.1416; 
        Scanner scanner = new Scanner(System.in); 
        
        
        System.out.println("Ingrese el radio del ciruculo: ");
        double radio = scanner.nextDouble(); 
        
        double area = PI * radio * radio; 
        
        System.out.println("El área del circulo es igual a: " + area);
        
        scanner.close();
        
    }
    
}
