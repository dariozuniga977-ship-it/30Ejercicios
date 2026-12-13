/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond9_tarifaestacionamiento;
import java.util.Scanner; 

public class Cond9_TarifaEstacionamiento {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        double TarifaBase = 5000; 
        double HoraExtra = 2000; 
        double TotalAPagar; 
        
        System.out.println("Cuantas horas estaciono?");
        int Horas = scanner.nextInt(); 
        
        if(Horas <= 2) {
            TotalAPagar = TarifaBase;
            System.out.println("Valor a pagar" + TotalAPagar + "Pesos");
        } else {
            TotalAPagar = TarifaBase + ((Horas-2)* HoraExtra);
            System.out.println("El valor total más las horas extras es igual a: " + TotalAPagar + "Pesos");
            
        }
        
        scanner.close();
        
    }
    
}
