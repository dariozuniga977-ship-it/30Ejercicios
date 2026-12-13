/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej7_celsiusafahrenheit;
import java.util.Scanner; 

public class EJ7_CelsiusAFahrenheit {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese grados Celsius");
        double Celsius = scanner.nextDouble(); 
        
        Double Fahrenheit = (1.8 * Celsius) + 32; 
        
        System.out.println("Los grado en Fahrenheit son:  " + Fahrenheit);
        
        scanner.close();
        
    }
    
}
