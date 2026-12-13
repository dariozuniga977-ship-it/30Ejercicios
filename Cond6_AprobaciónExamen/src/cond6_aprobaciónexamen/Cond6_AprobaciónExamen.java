/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond6_aprobaciónexamen;
import java.util.Scanner; 

public class Cond6_AprobaciónExamen { 
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese su nota");
        double Nota = scanner.nextDouble(); 
        
        if(Nota >= 3.0) {
            System.out.println("Ha aprobado la materia");
        } else {
            System.out.println("Ha reprobado la materia");
            
            scanner.close();
        }
        
    }
    
}
