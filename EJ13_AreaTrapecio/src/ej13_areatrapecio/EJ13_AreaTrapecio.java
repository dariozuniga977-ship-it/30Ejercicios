/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej13_areatrapecio;
import java.util.Scanner; 

public class EJ13_AreaTrapecio {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Digite la base mayor");
        int BaseMayor = scanner.nextInt(); 
        
        System.out.println("Digite la base menor");
        int BaseMenor = scanner.nextInt(); 
        
        System.out.println("Digite la altura");
        int Altura = scanner.nextInt(); 
        
        double Área = ((BaseMayor + BaseMenor) * Altura) / 2;
        
        System.out.println("El área del trapecio es igual a: " + Área);
        
        scanner.close();
       
    }
    
}
