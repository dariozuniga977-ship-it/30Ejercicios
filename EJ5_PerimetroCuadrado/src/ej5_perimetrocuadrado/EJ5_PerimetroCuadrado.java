/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej5_perimetrocuadrado;
import java.util.Scanner; 

public class EJ5_PerimetroCuadrado {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese el lado 1: ");
        int Lado1 = scanner.nextInt(); 
        
        System.out.println("Ingrese el lado 2: ");
        int Lado2 = scanner.nextInt(); 
        
        System.out.println("Ingrese el lado 3: ");
        int Lado3 = scanner.nextInt();
        
        System.out.println("Ingrese el lado 4: ");
        int Lado4 = scanner.nextInt();
        
        int perimetro = Lado1 + Lado2 + Lado3 + Lado4; 
        
        System.out.println("El perimetro del cuadrado es: " + perimetro);
        
        scanner.close(); 

    }
    
}
