/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond1_verificaciónedad;
import java.util.Scanner; 

public class Cond1_VerificaciónEdad {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese su edad");
        int Edad = scanner.nextInt(); 
        
        if (Edad >= 18){
            System.out.println("Es mayor de edad");
    }   else {
            System.out.println("Es menor de edad");
        }
            scanner.close();
}
    
}
