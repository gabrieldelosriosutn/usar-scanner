/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package usarscanner;

import java.util.Scanner;

/**
 *
 * @author gabriel
 */
public class UsarScanner {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String nombre;
        int edad;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su nombre: ");
        nombre = scanner.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = scanner.nextInt();
        
        System.out.println("Nombre: " + nombre + ", edad: " + edad);
    }
    
}
