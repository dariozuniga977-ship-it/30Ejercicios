/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej18_indicemasacorporal;
import java.util.Scanner; 

public class EJ18_IndiceMasaCorporal {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese su peso");
        double Peso = scanner.nextDouble(); 
        
        System.out.println("Ingrese su altura");
        double Altura = scanner.nextDouble(); 
        
        double IMC = Peso / (Altura * Altura); 
        
        System.out.println("Su indice de masa corporal es: " + IMC);
        
        scanner.close();
   
    }
    
}
