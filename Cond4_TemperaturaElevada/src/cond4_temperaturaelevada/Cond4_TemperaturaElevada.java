/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond4_temperaturaelevada;
import java.util.Scanner; 

public class Cond4_TemperaturaElevada {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese temperatura");
        double Temperatura = scanner.nextDouble(); 
        
        if(Temperatura >= 35) {
            System.out.println("Alerta por alta temperatura");
        } else {
            System.out.println("Temperatura moderada");
            
            scanner.close();
        }
    }
    
}
