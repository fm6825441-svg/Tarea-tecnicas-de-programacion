/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg8;

import java.util.Scanner;

/**
 *
 * @author Joe Medina
 */
public class EJERCICIO8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        String clave;

        do {
            System.out.print("Ingrese contraseña: ");
            clave = sc.next();
        } while (!clave.equals("java2026"));

        System.out.println("Acceso concedido");
    }
}
        // TODO code application logic here
    
    

