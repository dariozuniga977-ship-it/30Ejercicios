/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej10_horaminutosegundo;
import java.util.Scanner; 

public class EJ10_HoraMinutoSegundo {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese la cantidad de horas");
        int Hora = scanner.nextInt();
        
        double Minuto = Hora * 60; 
        
        System.out.println("La cantidad de minutos es igual a: " + Minuto);
        
        double Segundo = Minuto * 60; 
        
        System.out.println("La cantidad de segundos es: " + Segundo);
        
        scanner.close();     

    }
    
}
