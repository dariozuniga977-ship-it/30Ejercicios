/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond3_positivonegativo;
import java.util.Scanner; 

public class Cond3_PositivoNegativo {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese el numero");
        int Numero = scanner.nextInt(); 
        
        if(Numero>=0) {
            System.out.println("El numero es positivo");
        } else {
            System.out.println("El numero es negativo");
            
            scanner.close();
        }
    }
    
}
