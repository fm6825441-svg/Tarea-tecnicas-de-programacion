/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg2;

import java.util.Scanner;

/**
 *
 * @author jahir
 */
public class EJERCICIO2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.print("Número 1: ");
        int n1 = sc.nextInt();
        System.out.print("Número 2: ");
        int n2 = sc.nextInt();

        System.out.println("Suma: " + (n1 + n2));
        System.out.println("Resta: " + (n1 - n2));
        System.out.println("Multiplicación: " + (n1 * n2));
        System.out.println("División: " + (n1 / n2));
        System.out.println("Residuo: " + (n1 % n2));
    }
    
}
