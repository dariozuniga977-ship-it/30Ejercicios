/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej18_velocidadmedia;
import java.util.Scanner; 

public class EJ19_VelocidadMedia {
    public static void main(String[] args) {
        
            Scanner scanner = new Scanner(System.in); 
            
            System.out.println("Ingrese distancia de recorrido");
            double Distancia = scanner.nextDouble(); 
            
            System.out.println("Ingrese el tiempo");
            double Tiempo = scanner.nextDouble(); 
            
            double VelocidadMedia = Distancia / Tiempo;  
            
            System.out.println("La velocidad media es de: " + VelocidadMedia);
            
            scanner.close();
      
    }
    
}
