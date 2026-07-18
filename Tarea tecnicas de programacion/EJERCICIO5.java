/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg5;

import java.util.Scanner;

/**
 *
 * @author Joe Medina
 */
public class EJERCICIO5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese una calificación (0 - 10): ");
        double nota = scanner.nextDouble();
        
        if (nota >= 9 && nota <= 10) {
            System.out.println("Excelente");
        } else if (nota >= 8 && nota < 9) {
            System.out.println("Muy Bueno");
        } else if (nota >= 7 && nota < 8) {
            System.out.println("Bueno");
        } else if (nota >= 5 && nota < 7) {
            System.out.println("Regular");
        } else if (nota >= 0 && nota < 5) {
            System.out.println("Deficiente");
        } else {
            System.out.println("Calificación fuera de rango.");
        }
        // TODO code application logic here
    }
    
}
