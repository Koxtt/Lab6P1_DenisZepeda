/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab64p1_deniszepeda;

import java.util.Random;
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
    static Random r = new Random();
    static char continuar;

    public static void main(String[] args) {
        int opc;
        do {
            System.out.println("MENU");
            System.out.println("1) DRUNK DAZED");
            System.out.println("2) SUBARRAYS MANUAL");
            System.out.println("3) BUSQUEDA LINEAL");
            System.out.println("4) SALIR");
            opc = entry.nextInt();
            while (opc < 1 || opc > 4) {
                System.out.println("Error Ingrese una opcion dentro dedl rango [1-4]");
                System.out.println("Seleccione una opcion valida");
                opc = entry.nextInt();
            }
        } while (opc < 1 || opc > 4);

        switch (opc) {
            case 1:
                DrunkDazed();
                break;
            case 2:
                SubArrays();
                break;
            case 3:
                BusquedaLineal();
                break;
            case 4:
                break;
            default:
                break;
        }

    }

    public static void DrunkDazed() {
        int posActual = r.nextInt(2);
        int tamano = 11;
        char[] camino = new char[tamano];

        int i = 0;
        while (i < tamano) {
            camino[i] = '_';
            i = i + 1;
        }

        posActual = tamano / 2;
        camino[posActual] = 'x';
        int totalpasos = 0;
        String salida = "";

        boolean ejecutando = true;
        while (ejecutando==true) {
            int lado = r.nextInt(2);
            if (lado == 0) {
                posActual = posActual - 1;
            } else {
                posActual = posActual + 1;
            }

            totalpasos += 1;
            if (posActual < 0) {

                salida = "Izquierda";
                ejecutando = false;
                //posActual += -1;

            } else {
                if (posActual > 0) {

                    salida = "Derecha";
                    ejecutando = false;
                   // posActual += 1;
                } else {
                    camino[posActual] = 'x';
                }

            }
            System.out.println("Camino Final");
            i = 0;

            do {
                i = i + 1;
                System.out.print("[" + camino[i] + "]");

            } while (i < tamano);
            System.out.println();
            System.out.println("El peaton salio por el extremo: " + salida);
            System.out.println("La cantidad total de pasos fue de: " + totalpasos);
        }

    }

    public static void SubArrays() {
        System.out.println("SubArrays");
//         int tamano = {1,50};
         
    }

    public static void BusquedaLineal() {
        int contapariciones = 0;
        boolean encontro = false;
        System.out.println("BusquedaLineal");
        int[] listaNumeros = new int [10];
        entry.nextLine();
        int x = r.nextInt(1, 50);
//        boolean encontro = false;
//        for (int i = 0; i < listaNumeros.length; i++) {
//            if (listaNumeros[].equalsIgnoreCase(x)) {
//              listaNumeros  
        System.out.println("Arreglo arreglado ");
        int i = 0;
        while (i < listaNumeros.length) {
            listaNumeros[i] = r.nextInt(50) + 1;
            System.out.print("[" + listaNumeros [i] + "]");
            i+=1;
        }
        System.out.println();
        System.out.print("Imgrese un numero a buscar: ");
        int numero = entry.nextInt();
        
       
        for (int k = 0; k < listaNumeros.length; k++) {
            if (listaNumeros[k] == numero) {
                    encontro = true;
                    break;
//                if (listaNumeros[k].equalsIgnoreCase(numero)) {
//                    encontro = true;
//                    break;
//                }
            }
        }
        entry.nextLine();
        if (encontro) {
            System.out.println("El numero fue encontrado " );
            contapariciones++;
            System.out.println("Cantidad de apariciones "+contapariciones);
        } else {
            System.out.println("El numero no fue encontrado ");
        }
    }
}
