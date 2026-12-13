/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond5_parimpar;
import java.util.Scanner; 

public class Cond5_ParImpar {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese numero");
        int Numero = scanner.nextInt(); 
        
        if(Numero %2 == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("Es impar");
            
            scanner.close();
        }
       
    }
    
}
