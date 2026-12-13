/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond8_controlacceso;
import java.util.Scanner; 

public class Cond8_ControlAcceso {
    public static void main(String[] args) {
      
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese Edad");
        int Edad = scanner.nextInt(); 
        
        if(Edad >=18){
            System.out.println("Puede ingresar");
        } else {
            System.out.println("No puede ingresar");
            
            scanner.close();
        }
    }
    
}
