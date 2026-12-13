/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej17_distanciaentre2puntos;
import java.util.Scanner; 

public class EJ17_DistanciaEntre2Puntos {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese punto x1");
        double X1 = scanner.nextDouble(); 
        
        System.out.println("Ingrese a y1");
        double Y1 = scanner.nextDouble(); 
        
        System.out.println("Ingrese a x2");
        double X2 = scanner.nextDouble(); 
        
        System.out.println("Ingrese a y2");
        double Y2 = scanner.nextDouble(); 
        
        double DX = X2 - X1; 
        
        System.out.println("La distancia de DX es: " + DX);
        
        double DY = Y2 - Y1; 
        
        System.out.println("La distancia de DY es: " + DY);
        
        double Distancia = (DX * DX) + (DY * DY); 
        
        System.out.println("La distancia es: " + Distancia);
        
        scanner.close();
        
        
    }
    
}
