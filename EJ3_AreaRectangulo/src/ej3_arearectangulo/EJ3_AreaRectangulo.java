/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej3_arearectangulo;
import java.util.Scanner; 

public class EJ3_AreaRectangulo {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese la base");
        int base = scanner.nextInt();
        
        System.out.println("Ingrese la altura");
        int altura = scanner.nextInt();
        
        int area = (base * altura) / 2; 
        
        System.out.println("El área del rectangulo es: " + area);
        
        scanner.close(); 
        
        
    }
    
}
