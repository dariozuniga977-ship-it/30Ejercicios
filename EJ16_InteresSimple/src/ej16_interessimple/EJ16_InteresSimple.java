/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej16_interessimple;
import java.util.Scanner; 

public class EJ16_InteresSimple {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        double Capital = 0; 
        
        System.out.println("Ingrese el capital inicial");
        double CapitalInicial = scanner.nextDouble();
        
        System.out.println("Ingrese su tasa anual");
        double TasaAnual = scanner.nextDouble(); 
        
        System.out.println("Ingrese su tiempo en años");
        int Tiempo = scanner.nextInt(); 
        
        double InteresGenerado = (CapitalInicial * TasaAnual *Tiempo);
        
        System.out.println("El interés generado es: " + InteresGenerado);
        
        scanner.close();
        
        
 
    }
    
}
