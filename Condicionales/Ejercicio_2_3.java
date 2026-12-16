package Condicionales;

import java.util.Scanner;

/**
Solicitar dos números distintos y mostrar cual es el mayor.
 */
public class Ejercicio_2_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // solicito 2 numeros distintos 
        System.out.print("Ingrese valor de num 1: ");
        int n1 = sc.nextInt();
        System.out.print("Ingrese valor de num 2: ");
        int n2 = sc.nextInt();
        int mayor = 0;
        // calculo el mayor y lo guardo 
        if (n1 > n2) {
                mayor = n1;
        } else if (n2 > n1) {
                mayor = n2;
                }
        // muestro cual es el mayor 
        System.out.print("El num mayor es: " + mayor);                                                                                                                                                                           
    }
}