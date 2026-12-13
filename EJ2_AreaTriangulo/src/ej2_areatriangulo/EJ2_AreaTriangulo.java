/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej2_areatriangulo;
import java.util.Scanner;

public class EJ2_AreaTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese la base");
        double base = scanner.nextDouble(); 
        
        System.out.println("Ingrese la altura");
        double altura = scanner.nextDouble();
        
        double area = (base * altura) / 2; 
        
        System.out.println("El área del triangulo es: " + area);
        
        scanner.close();
        
    }
    
}
