/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab64p1_deniszepeda;

import java.util.Scanner;

/**
 *
 * @author MARY
 */
public class Lab64P1_DenisZepeda {

    /**
     * @param args the command line arguments
     */
    static Scanner entry = new Scanner(System.in);

    public static void main(String[] args) {
        int opc;
        do {
            System.out.println("MENU");
            System.out.println("1) DRUNK DAZED");
            System.out.println("2) SUBARRAYS MANUAL");
            System.out.println("3) BUSQUEDA LINEAL");
            System.out.println("4) SALIR");
            opc = entry.nextInt();
            while (opc<1 || opc>4) {                
                System.out.println("Error Ingrese una opcion dentro dedl rango [1-4]");
                
            }
        } while (opc < 1 || opc > 4);

        }
    }
    
}
