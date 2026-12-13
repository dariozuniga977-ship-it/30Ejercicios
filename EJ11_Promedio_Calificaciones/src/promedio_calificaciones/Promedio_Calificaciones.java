/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package promedio_calificaciones;
import java.util.Scanner; 

public class Promedio_Calificaciones {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese priemera nota");
        double Nota1 = scanner.nextDouble(); 
        
        System.out.println("Ingrese segunda nota");
        double Nota2 = scanner.nextDouble(); 
        
        System.out.println("Ingrese tercera nota");
        double Nota3 = scanner.nextDouble(); 
        
        double Promedio = (Nota1 + Nota2 + Nota3) / 3; 
        
        System.out.println("El promedio de las notas es: " + Promedio);
        
        scanner.close();
        
    }
    
}
