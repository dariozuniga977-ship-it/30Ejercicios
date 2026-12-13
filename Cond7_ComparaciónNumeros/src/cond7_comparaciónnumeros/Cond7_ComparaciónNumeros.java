/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond7_comparaciónnumeros;
import java.util.Scanner; 

public class Cond7_ComparaciónNumeros {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese primer numero");
        int Num1 = scanner.nextInt();
        
        System.out.println("Ingrese segundo numero");
        int Num2 = scanner.nextInt(); 
        
        if(Num1 > Num2) {
            System.out.println("El numero 1 es mayor");
        } else {
            if(Num1 < Num2) {
                System.out.println("El numero 1 es menor");
            } else {
                System.out.println("Son iguales");
                
                scanner.close();
            }
        }
    }
    
}
