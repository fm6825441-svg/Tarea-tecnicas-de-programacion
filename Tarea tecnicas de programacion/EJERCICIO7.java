/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg7;

import java.util.Scanner;

/**
 *
 * @author Joe Medina
 */
public class EJERCICIO7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        double suma = 0;
        double numero;
        
        while (true) {
            System.out.print("Ingrese un número: ");
            numero = scanner.nextDouble();
            
            if (numero < 0) {
                break;
            }
            
            suma += numero;
            contador++;
        }
        
        System.out.println("Cantidad de números ingresados: " + contador);
        System.out.println("Suma total: " + suma);
        // TODO code application logic here
    }
    
}
