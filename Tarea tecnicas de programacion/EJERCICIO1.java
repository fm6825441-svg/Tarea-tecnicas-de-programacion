/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejem;

import java.util.Scanner;

/**import java.util.Scanner;
 *
 * @author Joe
 */
public class Ejem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Ingrese su carrera: ");
        String carrera = scanner.nextLine();
        
        System.out.print("Ingrese su estatura: ");
        double estatura = scanner.nextDouble();
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");
    }
}
        // TODO code application logic here

    

