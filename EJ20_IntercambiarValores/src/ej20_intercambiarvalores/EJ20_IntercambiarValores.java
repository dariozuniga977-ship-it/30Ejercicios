/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej20_intercambiarvalores;
import java.util.Scanner; 

public class EJ20_IntercambiarValores {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese el valor de A");
        int A = scanner.nextInt(); 
        
        System.out.println("Ingrese el valor de B");
        int B = scanner.nextInt(); 
        
        int Temporal; 
        
        Temporal = A; 
        
        A=B; 
        
        B = Temporal; 
        
        System.out.println("La variable A queda" + A);
        
        System.out.println("La variable B queda" + B);
        
        scanner.close();
        
    }
    
}
