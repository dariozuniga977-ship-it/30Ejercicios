/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej1_suma;
import java.util.Scanner; 

public class Ej1_Suma {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingresa el primer numero");
        double num1 = scanner.nextDouble(); 
        
        System.out.println("Ingrese el segundo numero");
        double num2 = scanner.nextDouble();
        
        double suma = num1 + num2;
        
        System.out.println("la suma es: " + suma);
        
        scanner.close();
    }
    
}
