/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cond2_fechanacimiento;
import java.util.Scanner; 

public class Cond2_FechaNacimiento {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Ingrese el día de nacimiento");
        int DiaNac = scanner.nextInt(); 
        
        System.out.println("Ingrese el día actual");
        int DiaAct = scanner.nextInt(); 
        
        System.out.println("Ingrese el mes de Nacimiento");
        int MesNac = scanner.nextInt();
        
        System.out.println("Ingrese el mes actual");
        int MesAct = scanner.nextInt(); 
        
        System.out.println("Ingrese el año de nacimiento");
        int AñoNac = scanner.nextInt(); 
        
        System.out.println("Ingrese año actual");
        int AñoAct = scanner.nextInt(); 
        
        int Edad = AñoAct - AñoNac; 
        
        System.out.println("Su edad actual es: " + Edad);
        
        if(MesAct < MesNac) {
            System.out.println("Aún no cumple años");
        } else {
            if(MesAct == MesNac && DiaAct < DiaNac) {
                System.out.println("Aún no cumple años");
            } else {
                System.out.println("Motrar edad");
                
                scanner.close();
            }
        }
        
        
    }
    
}
