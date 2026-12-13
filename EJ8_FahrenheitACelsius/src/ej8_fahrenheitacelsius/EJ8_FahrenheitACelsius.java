/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej8_fahrenheitacelsius;
import java.util.Scanner; 

public class EJ8_FahrenheitACelsius {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite grados Fahrenheit");
        Double Fahrenheit = scanner.nextDouble();
        
        Double Celsius = (Fahrenheit - 32) * 5/9; 
        
        System.out.println("Los grados Celsius son: " + Celsius);
        
        scanner.close();
    }
    
}
