/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej12_calcular_salario;
import java.util.Scanner; 

public class EJ12_Calcular_Salario {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        double ValorHora = 8.338; 
        
        System.out.println("Ingrese la cantidad de horas");
        int Hora = scanner.nextInt();
        
        double Salario = ValorHora * Hora; 
        
        System.out.println("El salario correspondiente  a la cantidad de horas es de: " + Salario);
        
        scanner.close();
        
        
        
       
    }
    
}
