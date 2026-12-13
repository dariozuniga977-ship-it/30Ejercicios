/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond10_clasificacióntemperatura;
import java.util.Scanner; 

public class Cond10_ClasificaciónTemperatura {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese su temperatura en °C");
        int Temperatura = scanner.nextInt(); 
        
        if(Temperatura <= 0){
            System.out.println("Congelado");
        } else {
            if(Temperatura <=20){
                System.out.println("Frio");
            } else {
                if(Temperatura <= 30) {
                    System.out.println("Templado");
                } else {
                    System.out.println("Caliente");
                }
                scanner.close();
            }
        }
    }
    
}
